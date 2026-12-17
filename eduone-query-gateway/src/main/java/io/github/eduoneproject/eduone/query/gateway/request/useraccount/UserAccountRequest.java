package io.github.eduoneproject.eduone.query.gateway.request.useraccount;

import io.github.eduoneproject.eduone.query.gateway.request.useraccount.nested.*;
import lombok.Data;

import java.io.Serializable;

/**
 * 用户账号信息请求条件
 *
 * @author summerain0
 */
@Data
public class UserAccountRequest implements Serializable {
    /**
     * 账号查询请求条件
     */
    private AccountRequest account;

    /**
     * 用户查询请求条件
     */
    private UserRequest user;

    /**
     * 人员查询请求条件
     */
    private PersonRequest person;

    /**
     * 用户认证查询请求条件
     */
    private UserAuthRequest userAuth;

    /**
     * 账户角色查询请求条件
     */
    private AccountRoleRequest accountRole;
}
