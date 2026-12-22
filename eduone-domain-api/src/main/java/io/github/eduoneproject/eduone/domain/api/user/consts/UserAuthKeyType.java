package io.github.eduoneproject.eduone.domain.api.user.consts;

import lombok.Getter;

/**
 * 用户认证标识类型
 *
 * @author summerain0
 */
public enum UserAuthKeyType {
    /**
     * 手机号
     */
    PHONE("PHONE", "手机号"),
    /**
     * 证件号
     */
    ID_CARD("ID_CARD", "证件号");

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
    UserAuthKeyType(String code, String description) {
        this.code = code;
        this.description = description;
    }
}
