package io.github.eduoneproject.eduone.business.kernel.domain.user.agg;

import io.github.eduoneproject.eduone.business.kernel.domain.user.command.CreateUserAuthCommand;
import io.github.eduoneproject.eduone.business.kernel.domain.user.command.DisableUserAuthCommand;
import io.github.eduoneproject.eduone.business.kernel.domain.user.command.EnableUserAuthCommand;
import io.github.eduoneproject.eduone.business.kernel.domain.user.command.RemoveUserAuthCommand;
import io.github.eduoneproject.eduone.business.kernel.domain.user.command.UpdateUserAuthCommand;
import io.github.eduoneproject.eduone.domain.api.user.consts.UserAuthStatus;
import io.github.eduoneproject.eduone.domain.api.user.event.UserAuthCreatedEvent;
import io.github.eduoneproject.eduone.domain.api.user.event.UserAuthDisabledEvent;
import io.github.eduoneproject.eduone.domain.api.user.event.UserAuthEnabledEvent;
import io.github.eduoneproject.eduone.domain.api.user.event.UserAuthRemovedEvent;
import io.github.eduoneproject.eduone.domain.api.user.event.UserAuthUpdatedEvent;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

import java.time.OffsetDateTime;

/**
 * 用户认证聚合根
 *
 * @author summerain0
 */
@Slf4j
@Aggregate
public class UserAuthAgg {
    /**
     * 认证ID，由认证标识哈希计算得到
     */
    @AggregateIdentifier
    private String authId;

    /**
     * 用户ID
     */
    private String userId;

    /**
     * 认证类型
     *
     * @see io.github.eduoneproject.eduone.domain.api.user.consts.UserAuthType
     */
    private String authType;

    /**
     * 认证标识
     */
    private String authKey;

    /**
     * 认证标识类型
     *
     * @see io.github.eduoneproject.eduone.domain.api.user.consts.UserAuthKeyType
     */
    private String authKeyType;

    /**
     * 认证凭据
     */
    private String authSecret;

    /**
     * 状态
     *
     * @see UserAuthStatus
     */
    private String status;

    /**
     * 凭据过期时间
     */
    private OffsetDateTime expireTime;

    /**
     * 创建时间
     */
    private OffsetDateTime createTime;

    /**
     * 更新时间
     */
    private OffsetDateTime updateTime;

    /**
     * 是否已移除
     */
    private Boolean removed;

    public UserAuthAgg() {
    }

    @CommandHandler
    public UserAuthAgg(CreateUserAuthCommand command) {
        UserAuthCreatedEvent event = new UserAuthCreatedEvent();
        event.setAuthId(command.getAuthId());
        event.setUserId(command.getUserId());
        event.setAuthType(command.getAuthType());
        event.setAuthKey(command.getAuthKey());
        event.setAuthKeyType(command.getAuthKeyType());
        event.setAuthSecret(command.getAuthSecret());
        event.setExpireTime(command.getExpireTime());
        event.setCreateTime(command.getCreateTime());
        AggregateLifecycle.apply(event);
    }

    @CommandHandler
    public void handle(RemoveUserAuthCommand command) {
        UserAuthRemovedEvent event = new UserAuthRemovedEvent();
        event.setAuthId(command.getAuthId());
        event.setUserId(command.getUserId());
        event.setRemoveTime(command.getRemoveTime());
        AggregateLifecycle.apply(event);
    }

    @CommandHandler
    public void handle(EnableUserAuthCommand command) {
        UserAuthEnabledEvent event = new UserAuthEnabledEvent();
        event.setAuthId(command.getAuthId());
        event.setUserId(command.getUserId());
        event.setEnableTime(command.getEnableTime());
        AggregateLifecycle.apply(event);
    }

    @CommandHandler
    public void handle(DisableUserAuthCommand command) {
        UserAuthDisabledEvent event = new UserAuthDisabledEvent();
        event.setAuthId(command.getAuthId());
        event.setUserId(command.getUserId());
        event.setDisableTime(command.getDisableTime());
        AggregateLifecycle.apply(event);
    }

    @CommandHandler
    public void handle(UpdateUserAuthCommand command) {
        UserAuthUpdatedEvent event = new UserAuthUpdatedEvent();
        event.setAuthId(command.getAuthId());
        event.setUserId(command.getUserId());
        event.setAuthSecret(command.getAuthSecret());
        event.setUpdateTime(command.getUpdateTime());
        AggregateLifecycle.apply(event);
    }

    @EventSourcingHandler
    public void on(UserAuthCreatedEvent event) {
        this.authId = event.getAuthId();
        this.userId = event.getUserId();
        this.authType = event.getAuthType();
        this.authKey = event.getAuthKey();
        this.authKeyType = event.getAuthKeyType();
        this.authSecret = event.getAuthSecret();
        this.status = UserAuthStatus.Projection.of(event).getCode();
        this.expireTime = event.getExpireTime();
        this.createTime = event.getCreateTime();
        this.updateTime = event.getCreateTime();
        this.removed = false;
    }

    @EventSourcingHandler
    public void on(UserAuthRemovedEvent event) {
        this.authId = event.getAuthId();
        this.userId = event.getUserId();
        this.removed = true;
    }

    @EventSourcingHandler
    public void on(UserAuthEnabledEvent event) {
        this.authId = event.getAuthId();
        this.status = UserAuthStatus.Projection.of(event).getCode();
        this.updateTime = event.getEnableTime();
    }

    @EventSourcingHandler
    public void on(UserAuthDisabledEvent event) {
        this.authId = event.getAuthId();
        this.status = UserAuthStatus.Projection.of(event).getCode();
        this.updateTime = event.getDisableTime();
    }

    @EventSourcingHandler
    public void on(UserAuthUpdatedEvent event) {
        this.authId = event.getAuthId();
        this.authSecret = event.getAuthSecret();
        this.updateTime = event.getUpdateTime();
    }
}
