package io.github.eduoneproject.eduone.business.kernel.domain.role.command;

import io.github.eduoneproject.eduone.domain.api.role.consts.RoleStatus;
import lombok.Data;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * 创建角色命令
 *
 * @author summerain0
 */
@Data
public class CreateRoleCommand implements Serializable {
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
     * 状态
     *
     * @see RoleStatus
     */
    private String status;

    /**
     * 描述
     */
    private String description;

    /**
     * 创建时间
     */
    private OffsetDateTime createTime;
}
