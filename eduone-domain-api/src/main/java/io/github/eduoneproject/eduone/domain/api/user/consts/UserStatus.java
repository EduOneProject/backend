package io.github.eduoneproject.eduone.domain.api.user.consts;

import lombok.Getter;

/**
 * 用户状态
 *
 * @author summerain0
 */
public enum UserStatus {
    ACTIVE("ACTIVE", "正常"),
    INACTIVE("INACTIVE", "禁用"),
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
}
