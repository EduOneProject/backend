package io.github.eduoneproject.eduone.business.kernel.domain.user.agg;

import io.github.eduoneproject.eduone.business.kernel.domain.user.command.CreateUserCommand;
import io.github.eduoneproject.eduone.business.kernel.domain.user.command.DeleteUserCommand;
import io.github.eduoneproject.eduone.business.kernel.domain.user.command.DisableUserCommand;
import io.github.eduoneproject.eduone.business.kernel.domain.user.command.EnableUserCommand;
import io.github.eduoneproject.eduone.business.kernel.domain.user.command.UpdateUserCommand;
import io.github.eduoneproject.eduone.domain.api.user.consts.UserStatus;
import io.github.eduoneproject.eduone.domain.api.user.event.UserCreatedEvent;
import io.github.eduoneproject.eduone.domain.api.user.event.UserDeletedEvent;
import io.github.eduoneproject.eduone.domain.api.user.event.UserDisabledEvent;
import io.github.eduoneproject.eduone.domain.api.user.event.UserEnabledEvent;
import io.github.eduoneproject.eduone.domain.api.user.event.UserUpdatedEvent;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

import java.time.OffsetDateTime;

/**
 * 用户聚合根
 *
 * @author summerain0
 */
@Slf4j
@Aggregate
public class UserAgg {
    /**
     * 用户ID
     */
    @AggregateIdentifier
    private String id;

    /**
     * 用户编号
     */
    private String userNo;

    /**
     * 关联人员ID
     */
    private String personId;

    /**
     * 用户名
     */
    private String userName;

    /**
     * 头像
     */
    private String avatar;

    /**
     * 状态
     *
     * @see io.github.eduoneproject.eduone.domain.api.user.consts.UserStatus
     */
    private String status;

    /**
     * 最后登录时间
     */
    private OffsetDateTime lastLoginTime;

    /**
     * 最后登录IP
     */
    private String lastLoginIp;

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

    public UserAgg() {
    }

    @CommandHandler
    public UserAgg(CreateUserCommand command) {
        UserCreatedEvent event = new UserCreatedEvent();
        event.setId(command.getId());
        event.setUserNo(command.getUserNo());
        event.setPersonId(command.getPersonId());
        event.setUserName(command.getUserName());
        event.setAvatar(command.getAvatar());
        event.setStatus(command.getStatus());
        event.setCreateTime(command.getCreateTime());
        AggregateLifecycle.apply(event);
    }

    @CommandHandler
    public void handle(UpdateUserCommand command) {
        UserUpdatedEvent event = new UserUpdatedEvent();
        event.setId(command.getId());
        event.setUserNo(command.getUserNo());
        event.setPersonId(command.getPersonId());
        event.setUserName(command.getUserName());
        event.setAvatar(command.getAvatar());
        event.setStatus(command.getStatus());
        event.setUpdateTime(command.getUpdateTime());
        AggregateLifecycle.apply(event);
    }

    @CommandHandler
    public void handle(DeleteUserCommand command) {
        UserDeletedEvent event = new UserDeletedEvent();
        event.setId(command.getId());
        event.setDeleteTime(command.getDeleteTime());
        AggregateLifecycle.apply(event);
    }

    @CommandHandler
    public void handle(EnableUserCommand command) {
        UserEnabledEvent event = new UserEnabledEvent();
        event.setId(command.getId());
        event.setEnableTime(command.getEnableTime());
        AggregateLifecycle.apply(event);
    }

    @CommandHandler
    public void handle(DisableUserCommand command) {
        UserDisabledEvent event = new UserDisabledEvent();
        event.setId(command.getId());
        event.setDisableTime(command.getDisableTime());
        AggregateLifecycle.apply(event);
    }

    @EventSourcingHandler
    public void on(UserCreatedEvent event) {
        this.id = event.getId();
        this.userNo = event.getUserNo();
        this.personId = event.getPersonId();
        this.userName = event.getUserName();
        this.avatar = event.getAvatar();
        this.status = event.getStatus();
        this.createTime = event.getCreateTime();
        this.updateTime = event.getCreateTime();
        this.deleted = false;
    }

    @EventSourcingHandler
    public void on(UserUpdatedEvent event) {
        this.id = event.getId();
        this.userNo = event.getUserNo();
        this.personId = event.getPersonId();
        this.userName = event.getUserName();
        this.avatar = event.getAvatar();
        this.status = event.getStatus();
        this.updateTime = event.getUpdateTime();
    }

    @EventSourcingHandler
    public void on(UserDeletedEvent event) {
        this.id = event.getId();
        this.deleted = true;
    }

    @EventSourcingHandler
    public void on(UserEnabledEvent event) {
        this.id = event.getId();
        this.status = UserStatus.Projection.of(event).getCode();
        this.updateTime = event.getEnableTime();
    }

    @EventSourcingHandler
    public void on(UserDisabledEvent event) {
        this.id = event.getId();
        this.status = UserStatus.Projection.of(event).getCode();
        this.updateTime = event.getDisableTime();
    }
}
