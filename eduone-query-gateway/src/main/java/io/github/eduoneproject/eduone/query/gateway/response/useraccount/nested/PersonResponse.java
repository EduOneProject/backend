package io.github.eduoneproject.eduone.query.gateway.response.useraccount.nested;

import lombok.Data;

import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * 人员信息
 *
 * @author summerain0
 */
@Data
public class PersonResponse implements Serializable {
    /**
     * 人员ID
     */
    private String id;

    /**
     * 人员编号
     */
    private String personNo;

    /**
     * 真实姓名
     */
    private String realName;

    /**
     * 昵称
     */
    private String nickName;

    /**
     * 证件类型
     *
     * @see io.github.eduoneproject.eduone.domain.api.person.consts.IdCardType
     */
    private String idCardType;

    /**
     * 证件号
     */
    private String idCard;

    /**
     * 性别
     */
    private String gender;

    /**
     * 手机号
     */
    private String phoneNumber;

    /**
     * 邮箱
     */
    private String email;

    /**
     * 备注
     */
    private String remark;

    /**
     * 创建时间
     */
    private OffsetDateTime createTime;

    /**
     * 更新时间
     */
    private OffsetDateTime updateTime;
}