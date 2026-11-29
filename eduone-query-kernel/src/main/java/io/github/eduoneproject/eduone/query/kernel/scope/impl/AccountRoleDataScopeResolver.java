package io.github.eduoneproject.eduone.query.kernel.scope.impl;

import io.github.eduoneproject.eduone.common.consts.PrincipalType;
import io.github.eduoneproject.eduone.common.domain.context.ServiceContext;
import io.github.eduoneproject.eduone.common.domain.context.UserIdentity;
import io.github.eduoneproject.eduone.common.domain.scope.ResourceScope;
import io.github.eduoneproject.eduone.query.kernel.repository.scope.AccountRoleScopeRepository;
import io.github.eduoneproject.eduone.query.kernel.scope.DataScopeResolver;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;

import java.util.EnumSet;
import java.util.List;

/**
 * 基于账号角色的数据权限范围解析器
 *
 * @author summerain0
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class AccountRoleDataScopeResolver implements DataScopeResolver {
    private final AccountRoleScopeRepository accountRoleScopeRepository;

    @Override
    public ResourceScope resolve(ServiceContext serviceContext) {
        if (serviceContext == null) {
            return ResourceScope.none();
        }
        UserIdentity userIdentity = serviceContext.getUserIdentity();
        if (userIdentity == null) {
            return ResourceScope.none();
        }

        // 用户类型是系统的直接返回可以查看全量数据
        if (userIdentity.getType() == PrincipalType.SYSTEM) {
            return ResourceScope.all();
        }

        // 账号角色判断
        if (StringUtils.isAnyBlank(serviceContext.getUserId(), userIdentity.getAccountId())) {
            return ResourceScope.none();
        }
        List<String> scopeRawList = accountRoleScopeRepository.listRoleDataScope(userIdentity.getAccountId());
        if (CollectionUtils.isEmpty(scopeRawList)) {
            return ResourceScope.none();
        }
        EnumSet<ResourceScope.Type> scopes = EnumSet.noneOf(ResourceScope.Type.class);
        for (String raw : scopeRawList) {
            ResourceScope.Type type = ResourceScope.Type.parse(raw);
            if (type == null) {
                log.warn("未知的数据范围配置: accountId={}, dataScope={}", userIdentity.getAccountId(), raw);
                continue;
            }
            scopes.add(type);
        }

        // 有配置但一个都不认识：配置错误，拒绝
        if (scopes.isEmpty()) {
            return ResourceScope.none();
        }
        if (scopes.contains(ResourceScope.Type.ALL)) {
            return ResourceScope.all();
        }
        if (scopes.contains(ResourceScope.Type.SELF)) {
            return ResourceScope.self(userIdentity.getUserId());
        }

        log.warn("账号角色数据权限范围解析器未找到匹配的范围，将静默降级为无权限");
        return ResourceScope.none(); // 静默降级为无权限
    }
}
