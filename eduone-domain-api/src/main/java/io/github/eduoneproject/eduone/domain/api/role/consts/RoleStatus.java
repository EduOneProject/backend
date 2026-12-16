package io.github.eduoneproject.eduone.domain.api.role.consts;

import io.github.eduoneproject.eduone.domain.api.role.event.RoleDisabledEvent;
import io.github.eduoneproject.eduone.domain.api.role.event.RoleEnabledEvent;
import lombok.Getter;

/**
 * 角色状态
 *
 * @author summerain0
 */
public enum RoleStatus {
    /**
     * 正常
     */
    ACTIVE("ACTIVE", "正常"),
    /**
     * 停用
     */
    INACTIVE("INACTIVE", "停用");

    /**
     * 状态码
     */
    @Getter
    private final String code;

    /**
     * 状态描述
     */
    @Getter
    private final String description;

    /**
     * 枚举构造函数
     *
     * @param code        状态码
     * @param description 状态描述
     */
    RoleStatus(String code, String description) {
        this.code = code;
        this.description = description;
    }

    /**
     * 投影支持类
     */
    public static class Projection {
        public static RoleStatus of(@SuppressWarnings("unused") RoleEnabledEvent event) {
            return ACTIVE;
        }

        public static RoleStatus of(@SuppressWarnings("unused") RoleDisabledEvent event) {
            return INACTIVE;
        }
    }
}
