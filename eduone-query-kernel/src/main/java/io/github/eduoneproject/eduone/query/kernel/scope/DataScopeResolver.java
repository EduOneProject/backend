package io.github.eduoneproject.eduone.query.kernel.scope;

import io.github.eduoneproject.eduone.common.domain.context.ServiceContext;
import io.github.eduoneproject.eduone.common.domain.scope.ResourceScope;

/**
 * 数据权限范围解析器
 *
 * @author summerain0
 */
public interface DataScopeResolver {
    /**
     * 解析当前请求的可见数据范围
     *
     * @param serviceContext 服务上下文
     * @return 可见数据范围
     */
    ResourceScope resolve(ServiceContext serviceContext);
}
