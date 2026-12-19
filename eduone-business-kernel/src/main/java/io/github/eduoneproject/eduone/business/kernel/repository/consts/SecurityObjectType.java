package io.github.eduoneproject.eduone.business.kernel.repository.consts;

import lombok.Getter;

/**
 * 安全对象类型
 *
 * @author summerain0
 */
public enum SecurityObjectType {
    /**
     * 菜单功能
     * <p>包含菜单页面、按钮功能等等</p>
     */
    MENU_FUNCTION(1, "菜单功能"),
    /**
     * 方法
     */
    METHOD(2, "方法");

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
    SecurityObjectType(int code, String description) {
        this.code = code;
        this.description = description;
    }
}
