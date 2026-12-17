package io.github.eduoneproject.eduone.query.gateway.request.useraccount.nested;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * 角色查询请求条件
 *
 * @author summerain0
 */
@Data
public class AccountRoleRequest implements Serializable {
    /**
     * 角色ID列表
     */
    private List<String> roleIdList;

    /**
     * 角色类别列表
     */
    private List<String> roleCategoryList;

    /**
     * 状态
     *
     * @see io.github.eduoneproject.eduone.domain.api.account.consts.AccountRoleStatus
     */
    private String status;
}
