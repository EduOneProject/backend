package io.github.eduoneproject.eduone.domain.api.role.event;

import lombok.Data;

import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * 角色已更新事件
 *
 * @author summerain0
 */
@Data
public class RoleUpdatedEvent implements Serializable {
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
     *
     * @see io.github.eduoneproject.eduone.domain.api.role.consts.RoleType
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

    /**
     * 更新时间
     */
    private OffsetDateTime updateTime;
}
