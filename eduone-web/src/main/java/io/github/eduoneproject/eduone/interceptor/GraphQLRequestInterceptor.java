package io.github.eduoneproject.eduone.interceptor;

import graphql.ExecutionInput;
import graphql.ExecutionResult;
import graphql.GraphQLError;
import graphql.GraphqlErrorBuilder;
import graphql.language.*;
import graphql.parser.Parser;
import graphql.schema.DataFetcher;
import graphql.schema.GraphQLFieldDefinition;
import graphql.schema.GraphQLObjectType;
import graphql.schema.GraphQLSchema;
import io.github.eduoneproject.eduone.common.annotation.OptionalLogin;
import io.github.eduoneproject.eduone.common.domain.context.GraphqlRequestIdentity;
import io.github.eduoneproject.eduone.common.domain.context.ServiceContext;
import io.github.eduoneproject.eduone.common.domain.context.ServiceContextLocal;
import io.github.eduoneproject.eduone.common.exception.BasicRuntimeException;
import io.github.eduoneproject.eduone.config.CustomDataFetcherExceptionResolver;
import io.github.eduoneproject.eduone.consts.ApplicationErrorType;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.graphql.execution.GraphQlSource;
import org.springframework.graphql.execution.SelfDescribingDataFetcher;
import org.springframework.graphql.server.WebGraphQlInterceptor;
import org.springframework.graphql.server.WebGraphQlRequest;
import org.springframework.graphql.server.WebGraphQlResponse;
import org.springframework.graphql.support.DefaultExecutionGraphQlResponse;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import reactor.core.publisher.Mono;

import java.lang.reflect.Method;
import java.util.*;

/**
 * GraphQL请求拦截器
 *
 * @author summerain0
 */
@Slf4j
@Component
@RequiredArgsConstructor
@Order(Ordered.HIGHEST_PRECEDENCE)
public class GraphQLRequestInterceptor implements WebGraphQlInterceptor {
    private final GraphQlSource graphQlSource;

    @NonNull
    @Override
    public Mono<WebGraphQlResponse> intercept(@NonNull WebGraphQlRequest request, @NonNull Chain chain) {
        Set<String> graphqlMethods = resolveGraphqlMethod(request);
        ServiceContext serviceContext = ServiceContextLocal.getServiceContext();
        if (serviceContext != null) {
            GraphqlRequestIdentity graphqlRequestIdentity = GraphqlRequestIdentity.builder()
                    .methods(graphqlMethods)
                    .build();
            serviceContext.setGraphqlRequestIdentity(graphqlRequestIdentity);
        }
        if (requiresAuthentication(graphqlMethods) && !isAuthenticated()) {
            return Mono.just(buildUnauthorizedResponse(request));
        }
        return chain.next(request);
    }

    /**
     * 判断请求中的GraphQL方法是否存在需要登录的方法
     *
     * @param graphqlMethods GraphQL方法集合
     * @return 是否需要登录
     */
    private boolean requiresAuthentication(Set<String> graphqlMethods) {
        GraphQLSchema schema = graphQlSource.schema();
        for (String graphqlMethod : graphqlMethods) {
            int separatorIndex = graphqlMethod.indexOf('.');
            if (separatorIndex <= 0) {
                continue;
            }
            String operation = graphqlMethod.substring(0, separatorIndex);
            String fieldName = graphqlMethod.substring(separatorIndex + 1);
            GraphQLObjectType rootType = switch (operation) {
                case "QUERY" -> schema.getQueryType();
                case "MUTATION" -> schema.getMutationType();
                default -> null;
            };
            if (rootType == null) {
                continue;
            }
            GraphQLFieldDefinition fieldDefinition = rootType.getFieldDefinition(fieldName);
            if (fieldDefinition == null) {
                continue;
            }
            DataFetcher<?> dataFetcher = schema.getCodeRegistry().getDataFetcher(rootType, fieldDefinition);
            if (dataFetcher instanceof SelfDescribingDataFetcher<?> selfDescribingDataFetcher) {
                Method method = selfDescribingDataFetcher.asMethod();
                if (method != null && !method.isAnnotationPresent(OptionalLogin.class)) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * 判断当前请求是否已登录
     *
     * @return 是否已登录
     */
    private boolean isAuthenticated() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        return authentication != null
                && authentication.isAuthenticated()
                && !(authentication instanceof AnonymousAuthenticationToken);
    }

    /**
     * 构建未登录响应
     *
     * @param request GraphQL请求
     * @return GraphQL响应
     */
    private WebGraphQlResponse buildUnauthorizedResponse(WebGraphQlRequest request) {
        BasicRuntimeException exception = BasicRuntimeException.unauthorized();
        ApplicationErrorType errorType = ApplicationErrorType.UNAUTHORIZED;
        Map<String, Object> extensions = new HashMap<>();
        extensions.put(CustomDataFetcherExceptionResolver.EXTENSION_KEY_CODE, exception.getCode());
        extensions.put(CustomDataFetcherExceptionResolver.EXTENSION_KEY_RETRYABLE, ApplicationErrorType.retryable(errorType));
        GraphQLError error = GraphqlErrorBuilder.newError()
                .errorType(errorType)
                .message(exception.getMessage())
                .extensions(extensions)
                .build();
        ExecutionResult executionResult = ExecutionResult.newExecutionResult()
                .data(null)
                .addError(error)
                .build();
        ExecutionInput executionInput = request.toExecutionInput();
        return new WebGraphQlResponse(new DefaultExecutionGraphQlResponse(executionInput, executionResult));
    }

    /**
     * 解析GraphQL请求中的操作类型与方法名
     *
     * @param request GraphQL请求
     */
    @NonNull
    private Set<String> resolveGraphqlMethod(WebGraphQlRequest request) {
        try {
            // 获取请求操作名
            String requestOperationName = request.getOperationName();

            // 遍历文档中的所有操作定义
            Document document = Parser.parse(request.getDocument());
            Map<String, FragmentDefinition> fragmentDefinitionMap = new HashMap<>();
            for (Definition<?> definition : document.getDefinitions()) {
                if (definition instanceof FragmentDefinition fragmentDefinition) {
                    fragmentDefinitionMap.put(fragmentDefinition.getName(), fragmentDefinition);
                }
            }
            Set<String> graphqlMethods = new LinkedHashSet<>();
            for (Definition<?> definition : document.getDefinitions()) {
                if (!(definition instanceof OperationDefinition operationDefinition)) {
                    continue;
                }
                if (StringUtils.hasText(requestOperationName) && !requestOperationName.equals(operationDefinition.getName())) {
                    continue;
                }
                Set<String> methodNames = new LinkedHashSet<>();
                collectRootFieldNames(
                        operationDefinition.getSelectionSet(),
                        fragmentDefinitionMap,
                        methodNames,
                        new HashSet<>()
                );
                if (!methodNames.isEmpty()) {
                    methodNames.forEach(methodName -> graphqlMethods.add(String.format("%s.%s", operationDefinition.getOperation(), methodName)));
                }
            }

            return graphqlMethods;
        } catch (Exception e) {
            throw new BasicRuntimeException("GraphQL请求解析失败", e);
        }
    }

    /**
     * 递归收集根选择集中的字段名（即调用方法名）
     *
     * @param selectionSet          选择集
     * @param fragmentDefinitionMap 片段定义映射
     * @param methodNames           方法名集合
     * @param visitedFragmentNames  已访问片段名集合，避免片段循环引用
     */
    private void collectRootFieldNames(
            SelectionSet selectionSet,
            Map<String, FragmentDefinition> fragmentDefinitionMap,
            Set<String> methodNames,
            Set<String> visitedFragmentNames
    ) {
        if (selectionSet == null) {
            return;
        }
        for (Selection<?> selection : selectionSet.getSelections()) {
            if (selection instanceof Field field) {
                methodNames.add(field.getName());
            } else if (selection instanceof FragmentSpread fragmentSpread) {
                if (visitedFragmentNames.add(fragmentSpread.getName())) {
                    FragmentDefinition fragmentDefinition = fragmentDefinitionMap.get(fragmentSpread.getName());
                    if (fragmentDefinition != null) {
                        collectRootFieldNames(
                                fragmentDefinition.getSelectionSet(),
                                fragmentDefinitionMap,
                                methodNames,
                                visitedFragmentNames
                        );
                    }
                }
            } else if (selection instanceof InlineFragment inlineFragment) {
                collectRootFieldNames(
                        inlineFragment.getSelectionSet(),
                        fragmentDefinitionMap,
                        methodNames,
                        visitedFragmentNames
                );
            }
        }
    }
}
