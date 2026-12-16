package io.github.eduoneproject.eduone.domain.api.user.consts;

import io.github.eduoneproject.eduone.domain.api.user.event.UserCreatedEvent;
import io.github.eduoneproject.eduone.domain.api.user.event.UserDisabledEvent;
import io.github.eduoneproject.eduone.domain.api.user.event.UserEnabledEvent;
import lombok.Getter;

/**
 * 用户状态
 *
 * @author summerain0
 */
public enum UserStatus {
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
     * 编码
     */
    @Getter
    private final String code;

    /**
     * 描述
     */
    @Getter
    private final String description;

    /**
     * 枚举构造函数
     *
     * @param code        编码
     * @param description 描述
     */
    UserStatus(String code, String description) {
        this.code = code;
        this.description = description;
    }

    /**
     * 投影支持类
     */
    public static class Projection {
        public static UserStatus of(@SuppressWarnings("unused") UserCreatedEvent event) {
            return ACTIVE;
        }

        public static UserStatus of(@SuppressWarnings("unused") UserEnabledEvent event) {
            return ACTIVE;
        }

        public static UserStatus of(@SuppressWarnings("unused") UserDisabledEvent event) {
            return INACTIVE;
        }
    }
}
