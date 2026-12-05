package io.github.eduoneproject.eduone.domain.api.user.consts;

import io.github.eduoneproject.eduone.domain.api.user.event.*;
import lombok.Getter;

/**
 * 用户认证信息状态
 *
 * @author summerain0
 */
public enum UserAuthStatus {
    ACTIVE("ACTIVE", "正常"),
    INACTIVE("INACTIVE", "禁用"),
    LOCKED("LOCKED", "冻结");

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
    UserAuthStatus(String code, String description) {
        this.code = code;
        this.description = description;
    }

    /**
     * 投影支持类
     */
    public static class Projection {
        public static UserAuthStatus of(@SuppressWarnings("unused") UserAuthCreatedEvent event) {
            return ACTIVE;
        }

        public static UserAuthStatus of(@SuppressWarnings("unused") UserAuthEnabledEvent event) {
            return ACTIVE;
        }

        public static UserAuthStatus of(@SuppressWarnings("unused") UserAuthDisabledEvent event) {
            return INACTIVE;
        }

        public static UserAuthStatus of(@SuppressWarnings("unused") UserAuthLockedEvent event) {
            return LOCKED;
        }

        public static UserAuthStatus of(@SuppressWarnings("unused") UserAuthUnlockedEvent event) {
            return ACTIVE;
        }
    }
}
