package io.github.eduoneproject.eduone.domain.api.account.consts;

import lombok.Getter;

/**
 * 账号注册渠道
 *
 * @author summerain0
 */
public enum AccountChannel {
    /**
     * Web端
     */
    WEB("WEB", "Web端"),
    /**
     * H5端
     */
    H5("H5", "H5端"),
    /**
     * 批量导入
     */
    IMPORT("IMPORT", "批量导入"),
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
    AccountChannel(String code, String description) {
        this.code = code;
        this.description = description;
    }
}
