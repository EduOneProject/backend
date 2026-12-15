package io.github.eduoneproject.eduone.query.kernel.service.role.param;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

/**
 * 角色查询条件
 *
 * @author summerain0
 */
@Data
public class RoleKParam implements Serializable {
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
