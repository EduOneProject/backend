package io.github.eduoneproject.eduone.query.kernel.service.useraccount.param;

import io.github.eduoneproject.eduone.query.kernel.service.useraccount.param.nested.AccountKParam;
import io.github.eduoneproject.eduone.query.kernel.service.useraccount.param.nested.AccountRoleKParam;
import io.github.eduoneproject.eduone.query.kernel.service.useraccount.param.nested.PersonKParam;
import io.github.eduoneproject.eduone.query.kernel.service.useraccount.param.nested.UserAuthKParam;
import io.github.eduoneproject.eduone.query.kernel.service.useraccount.param.nested.UserKParam;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 用户账号查询条件
 *
 * @author summerain0
 */
@Data
public class UserAccountKParam implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 账号查询条件
     */
    private AccountKParam account;

    /**
     * 用户查询条件
     */
    private UserKParam user;

    /**
     * 人员查询条件
     */
    private PersonKParam person;

    /**
     * 用户认证查询条件
     */
    private UserAuthKParam userAuth;

    /**
     * 账号角色查询条件
     */
    private AccountRoleKParam accountRole;
}
