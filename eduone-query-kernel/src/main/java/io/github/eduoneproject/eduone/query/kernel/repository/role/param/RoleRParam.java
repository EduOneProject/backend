package io.github.eduoneproject.eduone.query.kernel.repository.role.param;

import io.github.eduoneproject.eduone.query.common.domain.param.ScopedParam;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;
import java.util.List;

/**
 * 角色查询条件
 *
 * @author summerain0
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class RoleRParam extends ScopedParam {
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 角色ID集合
     */
    private List<String> idList;

    /**
     * 角色编码
     */
    private String roleCode;

    /**
     * 角色名称
     */
    private String roleName;

    /**
     * 角色类型
     */
    private String roleType;

    /**
     * 数据范围
     */
    private String dataScope;

    /**
     * 状态
     */
    private String status;
}
