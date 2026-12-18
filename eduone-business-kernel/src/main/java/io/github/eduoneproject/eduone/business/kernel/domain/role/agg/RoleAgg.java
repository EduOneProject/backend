package io.github.eduoneproject.eduone.business.kernel.domain.role.agg;

import io.github.eduoneproject.eduone.business.kernel.domain.role.command.*;
import io.github.eduoneproject.eduone.domain.api.role.consts.RoleStatus;
import io.github.eduoneproject.eduone.domain.api.role.event.*;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

import java.time.OffsetDateTime;

/**
 * 角色聚合根
 *
 * @author summerain0
 */
@Slf4j
@Aggregate
public class RoleAgg {
    /**
     * 角色ID
     */
    @AggregateIdentifier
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

    /**
     * 更新时间
     */
    private OffsetDateTime updateTime;

    /**
     * 是否删除
     */
    private Boolean deleted;

    public RoleAgg() {
    }

    @CommandHandler
    public RoleAgg(CreateRoleCommand command) {
        RoleCreatedEvent event = new RoleCreatedEvent();
        event.setId(command.getId());
        event.setRoleCode(command.getRoleCode());
        event.setRoleName(command.getRoleName());
        event.setRoleType(command.getRoleType());
        event.setDataScope(command.getDataScope());
        event.setSort(command.getSort());
        event.setStatus(command.getStatus());
        event.setDescription(command.getDescription());
        event.setCreateTime(command.getCreateTime());
        AggregateLifecycle.apply(event);
    }

    @CommandHandler
    public void handle(UpdateRoleCommand command) {
        RoleUpdatedEvent event = new RoleUpdatedEvent();
        event.setId(command.getId());
        event.setRoleCode(command.getRoleCode());
        event.setRoleName(command.getRoleName());
        event.setRoleType(command.getRoleType());
        event.setDataScope(command.getDataScope());
        event.setSort(command.getSort());
        event.setDescription(command.getDescription());
        event.setUpdateTime(command.getUpdateTime());
        AggregateLifecycle.apply(event);
    }

    @CommandHandler
    public void handle(DeleteRoleCommand command) {
        RoleDeletedEvent event = new RoleDeletedEvent();
        event.setId(command.getId());
        event.setDeleteTime(command.getDeleteTime());
        AggregateLifecycle.apply(event);
    }

    @CommandHandler
    public void handle(EnableRoleCommand command) {
        RoleEnabledEvent event = new RoleEnabledEvent();
        event.setId(command.getId());
        event.setEnableTime(command.getEnableTime());
        AggregateLifecycle.apply(event);
    }

    @CommandHandler
    public void handle(DisableRoleCommand command) {
        RoleDisabledEvent event = new RoleDisabledEvent();
        event.setId(command.getId());
        event.setDisableTime(command.getDisableTime());
        AggregateLifecycle.apply(event);
    }

    @EventSourcingHandler
    public void on(RoleCreatedEvent event) {
        this.id = event.getId();
        this.roleCode = event.getRoleCode();
        this.roleName = event.getRoleName();
        this.roleType = event.getRoleType();
        this.dataScope = event.getDataScope();
        this.sort = event.getSort();
        this.status = event.getStatus();
        this.description = event.getDescription();
        this.createTime = event.getCreateTime();
        this.updateTime = event.getCreateTime();
        this.deleted = false;
    }

    @EventSourcingHandler
    public void on(RoleUpdatedEvent event) {
        this.id = event.getId();
        this.roleCode = event.getRoleCode();
        this.roleName = event.getRoleName();
        this.roleType = event.getRoleType();
        this.dataScope = event.getDataScope();
        this.sort = event.getSort();
        this.description = event.getDescription();
        this.updateTime = event.getUpdateTime();
    }

    @EventSourcingHandler
    public void on(RoleDeletedEvent event) {
        this.id = event.getId();
        this.deleted = true;
    }

    @EventSourcingHandler
    public void on(RoleEnabledEvent event) {
        this.id = event.getId();
        this.status = RoleStatus.Projection.of(event).getCode();
        this.updateTime = event.getEnableTime();
    }

    @EventSourcingHandler
    public void on(RoleDisabledEvent event) {
        this.id = event.getId();
        this.status = RoleStatus.Projection.of(event).getCode();
        this.updateTime = event.getDisableTime();
    }
}
