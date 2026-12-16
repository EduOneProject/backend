package io.github.eduoneproject.eduone.domain.api.account.consts;

import io.github.eduoneproject.eduone.domain.api.account.event.AccountRoleDisabledEvent;
import io.github.eduoneproject.eduone.domain.api.account.event.AccountRoleEnabledEvent;
import io.github.eduoneproject.eduone.domain.api.account.event.AccountRoleGrantedEvent;
import lombok.Getter;

/**
 * 账号角色状态
 *
 * @author summerain0
 */
public enum AccountRoleStatus {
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
    AccountRoleStatus(String code, String description) {
        this.code = code;
        this.description = description;
    }

    /**
     * 投影支持类
     */
    public static class Projection {
        public static AccountRoleStatus of(@SuppressWarnings("unused") AccountRoleGrantedEvent event) {
            return ACTIVE;
        }

        public static AccountRoleStatus of(@SuppressWarnings("unused") AccountRoleEnabledEvent event) {
            return ACTIVE;
        }

        public static AccountRoleStatus of(@SuppressWarnings("unused") AccountRoleDisabledEvent event) {
            return INACTIVE;
        }
    }
}
