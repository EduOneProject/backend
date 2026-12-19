package io.github.eduoneproject.eduone.business.kernel.repository.consts;

import lombok.Getter;

/**
 * 安全对象访问类型
 *
 * @author summerain0
 */
public enum SecurityObjectAccessorType {
    /**
     * 角色
     */
    ROLE(1, "角色");

    /**
     * 编码
     */
    @Getter
    private final int code;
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
    SecurityObjectAccessorType(int code, String description) {
        this.code = code;
        this.description = description;
    }
}
