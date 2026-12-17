package io.github.eduoneproject.eduone.query.kernel.service.useraccount.param.nested;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

/**
 * 账号角色查询条件
 *
 * @author summerain0
 */
@Data
public class AccountRoleKParam implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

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
     */
    private String status;
}
