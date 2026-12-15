package io.github.eduoneproject.eduone.domain.api.person.consts;

import lombok.Getter;

/**
 * 证件类型枚举
 *
 * @author summerain0
 */
public enum IdCardType {
    /**
     * 中华人民共和国居民身份证
     */
    RESIDENT_ID_CARD("RESIDENT_ID_CARD", "中华人民共和国居民身份证"),
    /**
     * 中国人民解放军军官证
     */
    MILITARY_OFFICER_CARD("MILITARY_OFFICER_CARD", "中国人民解放军军官证"),
    /**
     * 中国人民武装警察警官证
     */
    ARMED_POLICE_OFFICER_CARD("ARMED_POLICE_OFFICER_CARD", "中国人民武装警察警官证"),
    /**
     * 香港特区护照/港澳居民来往内地通行证
     */
    HK_PASSPORT_OR_HOME_RETURN_PERMIT("HK_PASSPORT_OR_HOME_RETURN_PERMIT", "香港特区护照/港澳居民来往内地通行证"),
    /**
     * 澳门特区护照/港澳居民来往内地通行证
     */
    MACAO_PASSPORT_OR_HOME_RETURN_PERMIT("MACAO_PASSPORT_OR_HOME_RETURN_PERMIT", "澳门特区护照/港澳居民来往内地通行证"),
    /**
     * 台湾居民来往大陆通行证
     */
    TAIWAN_RESIDENT_MAINLAND_PERMIT("TAIWAN_RESIDENT_MAINLAND_PERMIT", "台湾居民来往大陆通行证"),
    /**
     * 外国人护照
     */
    FOREIGNER_PASSPORT("FOREIGNER_PASSPORT", "外国人护照"),
    /**
     * 中华人民共和国普通护照
     */
    ORDINARY_PASSPORT("ORDINARY_PASSPORT", "中华人民共和国普通护照"),
    /**
     * 港澳台居民居住证
     */
    HK_MACAO_TAIWAN_RESIDENCE_PERMIT("HK_MACAO_TAIWAN_RESIDENCE_PERMIT", "港澳台居民居住证"),
    /**
     * 外国人永久居留身份证
     */
    FOREIGNER_PERMANENT_RESIDENCE_ID("FOREIGNER_PERMANENT_RESIDENCE_ID", "外国人永久居留身份证"),
    /**
     * 其他身份证证件
     */
    OTHER_ID_CARD("OTHER_ID_CARD", "其他身份证证件");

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
    IdCardType(String code, String desc) {
        this.code = code;
        this.desc = desc;
    }
}
