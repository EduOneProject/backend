package io.github.eduoneproject.eduone.domain.api.account.consts;

import io.github.eduoneproject.eduone.domain.api.account.event.*;
import lombok.Getter;

/**
 * 账户认证信息状态
 *
 * @author summerain0
 */
public enum AccountAuthStatus {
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
    AccountAuthStatus(String code, String description) {
        this.code = code;
        this.description = description;
    }

    /**
     * 投影支持类
     */
    public static class Projection {
        public static AccountAuthStatus of(@SuppressWarnings("unused") AccountAuthCreatedEvent event) {
            return ACTIVE;
        }

        public static AccountAuthStatus of(@SuppressWarnings("unused") AccountAuthEnabledEvent event) {
            return ACTIVE;
        }

        public static AccountAuthStatus of(@SuppressWarnings("unused") AccountAuthDisabledEvent event) {
            return INACTIVE;
        }

        public static AccountAuthStatus of(@SuppressWarnings("unused") AccountAuthLockedEvent event) {
            return LOCKED;
        }

        public static AccountAuthStatus of(@SuppressWarnings("unused") AccountAuthUnlockedEvent event) {
            return ACTIVE;
        }
    }
}
