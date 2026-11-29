package io.github.eduoneproject.eduone.query.kernel.scope;

import io.github.eduoneproject.eduone.common.domain.context.ServiceContext;
import io.github.eduoneproject.eduone.common.domain.context.ServiceContextLocal;
import io.github.eduoneproject.eduone.query.common.domain.param.ScopedParam;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

/**
 * 数据权限范围注入器
 * <p>在查询服务层统一填充范围，不信任接口层传入的权限参数。</p>
 *
 * @author summerain0
 */
@Component
@RequiredArgsConstructor
public class ScopeInjector {
    private final DataScopeResolver dataScopeResolver;

    /**
     * 为查询参数注入当前请求的数据权限范围
     *
     * @param param 查询参数
     * @param <T>   查询参数类型
     * @return 查询参数
     */
    public <T extends ScopedParam> T inject(T param) {
        ServiceContext serviceContext = ServiceContextLocal.getServiceContext();
        param.setScope(dataScopeResolver.resolve(serviceContext));
        return param;
    }
}
