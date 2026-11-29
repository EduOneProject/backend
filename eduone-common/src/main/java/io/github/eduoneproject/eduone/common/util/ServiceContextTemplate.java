package io.github.eduoneproject.eduone.common.util;

import io.github.eduoneproject.eduone.common.consts.PrincipalType;
import io.github.eduoneproject.eduone.common.domain.context.ServiceContext;
import io.github.eduoneproject.eduone.common.domain.context.ServiceContextLocal;
import io.github.eduoneproject.eduone.common.domain.context.UserIdentity;
import lombok.extern.slf4j.Slf4j;

import java.util.function.Supplier;

/**
 * 服务上下文模板
 *
 * @author summerain0
 */
@Slf4j
public final class ServiceContextTemplate {
    /**
     * 系统身份用户ID，用于审计追溯
     */
    public static final String SYSTEM_USER_ID = "system";

    private ServiceContextTemplate() {
    }

    /**
     * 以系统身份执行
     *
     * @param taskName 任务名称
     * @param action   执行逻辑
     * @return 执行结果
     */
    public static <T> T executeAsSystem(String taskName, Supplier<T> action) {
        ServiceContext previous = ServiceContextLocal.getServiceContext();
        ServiceContext system = new ServiceContext();
        system.setUserIdentity(UserIdentity.builder()
                .userId(SYSTEM_USER_ID)
                .type(PrincipalType.SYSTEM)
                .build());
        ServiceContextLocal.setServiceContext(system);
        log.info("任务'{}'通过系统用户执行", taskName);
        try {
            return action.get();
        } finally {
            if (previous == null) {
                ServiceContextLocal.removeServiceContext();
            } else {
                ServiceContextLocal.setServiceContext(previous);
            }
        }
    }
}