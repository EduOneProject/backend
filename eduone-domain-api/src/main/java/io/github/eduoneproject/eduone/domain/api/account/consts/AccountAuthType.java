package io.github.eduoneproject.eduone.domain.api.account.consts;

import lombok.Getter;

/**
 * 账号认证类型
 *
 * @author summerain0
 */
public enum AccountAuthType {
    /**
     * 密码
     */
    PASSWORD("PASSWORD", "密码"),
    /**
     * 短信验证码
     */
    SMS("SMS", "短信验证码"),
    /**
     * 邮箱验证码
     */
    EMAIL("EMAIL", "邮箱验证码"),
    /**
     * 第三方
     */
    THIRD_PARTY("THIRD_PARTY", "第三方");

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
    AccountAuthType(String code, String description) {
        this.code = code;
        this.description = description;
    }
}
