package io.github.eduoneproject.eduone.interceptor;

import graphql.language.*;
import graphql.parser.Parser;
import io.github.eduoneproject.eduone.common.domain.context.GraphqlRequestIdentity;
import io.github.eduoneproject.eduone.common.domain.context.ServiceContext;
import io.github.eduoneproject.eduone.common.domain.context.ServiceContextLocal;
import io.github.eduoneproject.eduone.common.exception.BasicRuntimeException;
import lombok.NonNull;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.graphql.server.WebGraphQlInterceptor;
import org.springframework.graphql.server.WebGraphQlRequest;
import org.springframework.graphql.server.WebGraphQlResponse;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import reactor.core.publisher.Mono;

import java.util.*;

/**
 * GraphQL安全对象拦截器
 *
 * @author summerain0
 */
@Slf4j
@Component
@Order(Ordered.HIGHEST_PRECEDENCE)
public class GraphQLSecurityObjectInterceptor implements WebGraphQlInterceptor {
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
        return chain.next(request);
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
