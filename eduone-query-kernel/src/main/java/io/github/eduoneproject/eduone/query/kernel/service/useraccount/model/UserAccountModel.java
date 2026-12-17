package io.github.eduoneproject.eduone.query.kernel.service.useraccount.model;

import io.github.eduoneproject.eduone.query.kernel.service.user.model.UserModel;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

/**
 * 用户账号信息
 *
 * @author summerain0
 */
@Data
public class UserAccountModel implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 账号信息
     */
    private AccountModel account;

    /**
     * 用户信息
     */
    private UserModel user;

    /**
     * 人员信息
     */
    private PersonModel person;

    /**
     * 用户认证信息列表
     */
    private List<UserAuthModel> userAuthList;

    /**
     * 账号角色信息列表
     */
    private List<AccountRoleModel> accountRoleList;
}
