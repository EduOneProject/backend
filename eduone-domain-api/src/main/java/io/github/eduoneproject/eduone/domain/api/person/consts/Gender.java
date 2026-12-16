package io.github.eduoneproject.eduone.domain.api.person.consts;

import lombok.Getter;

/**
 * 性别枚举
 *
 * @author summerain0
 */
public enum Gender {
    /**
     * 男
     */
    MALE("MALE", "男"),
    /**
     * 女
     */
    FEMALE("FEMALE", "女"),
    /**
     * 未知
     */
    UNKNOWN("UNKNOWN", "未知");

    /**
     * 编码
     */
    @Getter
    private final String code;

    /**
     * 描述
     */
    @Getter
    private final String desc;

    /**
     * 枚举构造函数
     *
     * @param code 编码
     * @param desc 描述
     */
    Gender(String code, String desc) {
        this.code = code;
        this.desc = desc;
    }
}
