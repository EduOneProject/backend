package io.github.eduoneproject.eduone.domain.api.role.consts;

import lombok.Getter;

/**
 * 角色类型
 *
 * @author summerain0
 */
public enum RoleType {
    /**
     * 超级管理员
     */
    SUPER_ADMIN("SUPER_ADMIN", "超级管理员"),
    /**
     * 学员
     */
    STUDENT("STUDENT", "学员");

    /**
     * 编码码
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
     * @param code        状态码
     * @param description 状态描述
     */
    RoleType(String code, String description) {
        this.code = code;
        this.description = description;
    }
}
