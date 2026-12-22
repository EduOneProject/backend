package io.github.eduoneproject.eduone.business.kernel.appservice.dto;

import io.github.eduoneproject.eduone.domain.api.account.consts.AccountChannel;
import io.github.eduoneproject.eduone.domain.api.person.consts.Gender;
import io.github.eduoneproject.eduone.domain.api.person.consts.IdCardType;
import lombok.Data;

import java.io.Serializable;

/**
 * 学员注册参数
 *
 * @author summerain0
 */
@Data
public class StudentRegisterDto implements Serializable {
    /**
     * 注册渠道
     *
     * @see AccountChannel
     */
    private String registerChannel;

    /**
     * 密码
     */
    private String authPassword;

    /**
     * 证件类型
     *
     * @see IdCardType
     */
    private String idCardType;

    /**
     * 证件号
     */
    private String idCard;

    /**
     * 姓名
     */
    private String name;

    /**
     * 性别
     *
     * @see Gender
     */
    private String gender;

    /**
     * 手机号
     */
    private String phone;
}
