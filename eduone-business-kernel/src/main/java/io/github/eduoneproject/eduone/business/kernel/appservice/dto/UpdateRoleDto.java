package io.github.eduoneproject.eduone.business.kernel.appservice.dto;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 更新角色参数
 *
 * @author summerain0
 */
@Data
public class UpdateRoleDto implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 角色ID
     */
    private String id;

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
     * 排序
     */
    private Integer sort;

    /**
     * 描述
     */
    private String description;
}
