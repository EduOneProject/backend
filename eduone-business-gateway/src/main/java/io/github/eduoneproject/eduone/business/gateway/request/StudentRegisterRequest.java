package io.github.eduoneproject.eduone.business.gateway.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.io.Serializable;

/**
 * 学员注册请求体
 *
 * @author summerain0
 */
@Data
public class StudentRegisterRequest implements Serializable {
    /**
     * 注册渠道
     *
     * @see io.github.eduoneproject.eduone.domain.api.account.consts.AccountChannel
     */
    @NotBlank(message = "注册渠道不能为空")
    private String registerChannel;

    /**
     * 密码
     */
    @NotBlank(message = "密码不能为空")
    private String authPassword;

    /**
     * 证件类型
     *
     * @see io.github.eduoneproject.eduone.domain.api.person.consts.IdCardType
     */
    @NotBlank(message = "证件类型不能为空")
    private String idCardType;

    /**
     * 证件号
     */
    @NotBlank(message = "证件号不能为空")
    private String idCard;

    /**
     * 姓名
     */
    @NotBlank(message = "姓名不能为空")
    private String name;

    /**
     * 性别
     */
    private String gender;

    /**
     * 手机号
     */
    private String phone;
}
