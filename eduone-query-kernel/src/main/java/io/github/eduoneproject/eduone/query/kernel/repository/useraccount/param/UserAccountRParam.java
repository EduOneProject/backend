package io.github.eduoneproject.eduone.query.kernel.repository.useraccount.param;

import io.github.eduoneproject.eduone.query.kernel.repository.person.param.PersonRParam;
import io.github.eduoneproject.eduone.query.kernel.repository.user.param.UserRParam;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;
import java.util.List;

/**
 * 用户账号查询条件
 *
 * @author summerain0
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class UserAccountRParam extends UserRParam {
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 用户编号列表
     */
    private List<String> userNoList;

    /**
     * 账号查询条件
     */
    private AccountRParam account;

    /**
     * 人员查询条件
     */
    private PersonRParam person;

    /**
     * 用户认证查询条件
     */
    private UserAuthRParam userAuth;

    /**
     * 账号角色查询条件
     */
    private AccountRoleRParam accountRole;
}
