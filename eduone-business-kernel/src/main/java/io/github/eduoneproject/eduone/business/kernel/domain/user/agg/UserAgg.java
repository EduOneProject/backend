package io.github.eduoneproject.eduone.business.kernel.domain.user.agg;

import io.github.eduoneproject.eduone.business.kernel.domain.user.command.CreateUserCommand;
import io.github.eduoneproject.eduone.business.kernel.domain.user.command.DeleteUserCommand;
import io.github.eduoneproject.eduone.business.kernel.domain.user.command.UpdateUserCommand;
import io.github.eduoneproject.eduone.domain.api.user.event.UserCreatedEvent;
import io.github.eduoneproject.eduone.domain.api.user.event.UserDeletedEvent;
import io.github.eduoneproject.eduone.domain.api.user.event.UserUpdatedEvent;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.eventsourcing.annotation.EventSourcingHandler;
import org.axonframework.eventsourcing.annotation.reflection.EntityCreator;
import org.axonframework.extension.spring.stereotype.EventSourced;
import org.axonframework.messaging.commandhandling.annotation.CommandHandler;
import org.axonframework.messaging.eventhandling.gateway.EventAppender;

import java.time.OffsetDateTime;

/**
 * 用户聚合根
 *
 * @author summerain0
 */
@Slf4j
@EventSourced(tagKey = "UserAgg")
public class UserAgg {
    /**
     * 用户ID
     */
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

    @EntityCreator
    public UserAgg() {
    }

    @CommandHandler
    public static void handle(CreateUserCommand command, EventAppender eventAppender) {
        UserCreatedEvent event = new UserCreatedEvent();
        event.setId(command.getId());
        event.setUserNo(command.getUserNo());
        event.setPersonId(command.getPersonId());
        event.setUserName(command.getUserName());
        event.setAvatar(command.getAvatar());
        event.setStatus(command.getStatus());
        event.setCreateTime(command.getCreateTime());
        eventAppender.append(event);
    }

    @CommandHandler
    public static void handle(UpdateUserCommand command, EventAppender eventAppender) {
        UserUpdatedEvent event = new UserUpdatedEvent();
        event.setId(command.getId());
        event.setUserNo(command.getUserNo());
        event.setPersonId(command.getPersonId());
        event.setUserName(command.getUserName());
        event.setAvatar(command.getAvatar());
        event.setStatus(command.getStatus());
        event.setUpdateTime(command.getUpdateTime());
        eventAppender.append(event);
    }

    @CommandHandler
    public static void handle(DeleteUserCommand command, EventAppender eventAppender) {
        UserDeletedEvent event = new UserDeletedEvent();
        event.setId(command.getId());
        event.setDeleteTime(command.getDeleteTime());
        eventAppender.append(event);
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
}
