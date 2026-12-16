package io.github.eduoneproject.eduone.domain.api.account.consts;

import io.github.eduoneproject.eduone.domain.api.account.event.*;
import lombok.Getter;

/**
 * 账户状态
 *
 * @author summerain0
 */
public enum AccountStatus {
    /**
     * 正常
     */
    ACTIVE("ACTIVE", "正常"),
    /**
     * 禁用
     */
    INACTIVE("INACTIVE", "禁用"),
    /**
     * 锁定
     */
    LOCKED("LOCKED", "锁定");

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
    AccountStatus(String code, String description) {
        this.code = code;
        this.description = description;
    }

    /**
     * 投影支持类
     */
    public static class Projection {
        public static AccountStatus of(@SuppressWarnings("unused") AccountCreatedEvent event) {
            return ACTIVE;
        }

        public static AccountStatus of(@SuppressWarnings("unused") AccountEnabledEvent event) {
            return ACTIVE;
        }

        public static AccountStatus of(@SuppressWarnings("unused") AccountDisabledEvent event) {
            return INACTIVE;
        }

        public static AccountStatus of(@SuppressWarnings("unused") AccountLockedEvent event) {
            return LOCKED;
        }

        public static AccountStatus of(@SuppressWarnings("unused") AccountUnlockedEvent event) {
            return ACTIVE;
        }
    }
}
