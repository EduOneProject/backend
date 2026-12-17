package io.github.eduoneproject.eduone.query.gateway.response.useraccount;

import io.github.eduoneproject.eduone.query.gateway.response.useraccount.nested.*;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * 用户账号信息响应
 *
 * @author summerain0
 */
@Data
public class UserAccountResponse implements Serializable {
    /**
     * 账号信息
     */
    private AccountResponse account;

    /**
     * 用户信息
     */
    private UserResponse user;

    /**
     * 人员信息
     */
    private PersonResponse person;

    /**
     * 用户认证信息列表
     */
    private List<UserAuthResponse> userAuthList;

    /**
     * 账号角色信息列表
     */
    private List<AccountRoleResponse> accountRoleList;
}
