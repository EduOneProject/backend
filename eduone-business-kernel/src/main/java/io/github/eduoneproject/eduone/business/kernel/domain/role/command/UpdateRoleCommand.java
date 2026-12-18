package io.github.eduoneproject.eduone.business.kernel.domain.role.command;

import lombok.Data;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * 更新角色命令
 *
 * @author summerain0
 */
@Data
public class UpdateRoleCommand implements Serializable {
    /**
     * 角色ID
     */
    @TargetAggregateIdentifier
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
