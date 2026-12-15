package io.github.eduoneproject.eduone.business.kernel.appservice.dto;

import lombok.Data;

import java.io.Serializable;

/**
 * 修改密码参数
 *
 * @author summerain0
 */
@Data
public class ChangePasswordDto implements Serializable {
    /**
     * 用户ID
     */
    private String userId;

    /**
     * 原密码
     */
    private String oldPassword;

    /**
     * 新密码
     */
    private String newPassword;
}
