package io.github.eduoneproject.eduone.business.kernel.domain.user.agg;

import io.github.eduoneproject.eduone.business.kernel.domain.user.command.CreateUserAuthCommand;
import io.github.eduoneproject.eduone.business.kernel.domain.user.command.DisableUserAuthCommand;
import io.github.eduoneproject.eduone.business.kernel.domain.user.command.EnableUserAuthCommand;
import io.github.eduoneproject.eduone.business.kernel.domain.user.command.LockUserAuthCommand;
import io.github.eduoneproject.eduone.business.kernel.domain.user.command.RemoveUserAuthCommand;
import io.github.eduoneproject.eduone.business.kernel.domain.user.command.UnlockUserAuthCommand;
import io.github.eduoneproject.eduone.domain.api.user.consts.UserAuthStatus;
import io.github.eduoneproject.eduone.domain.api.user.event.UserAuthCreatedEvent;
import io.github.eduoneproject.eduone.domain.api.user.event.UserAuthDisabledEvent;
import io.github.eduoneproject.eduone.domain.api.user.event.UserAuthEnabledEvent;
import io.github.eduoneproject.eduone.domain.api.user.event.UserAuthLockedEvent;
import io.github.eduoneproject.eduone.domain.api.user.event.UserAuthRemovedEvent;
import io.github.eduoneproject.eduone.domain.api.user.event.UserAuthUnlockedEvent;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.eventsourcing.annotation.EventSourcingHandler;
import org.axonframework.eventsourcing.annotation.reflection.EntityCreator;
import org.axonframework.extension.spring.stereotype.EventSourced;
import org.axonframework.messaging.commandhandling.annotation.CommandHandler;
import org.axonframework.messaging.eventhandling.gateway.EventAppender;

import java.time.OffsetDateTime;

/**
 * 用户认证聚合根
 *
 * @author summerain0
 */
@Slf4j
@EventSourced(tagKey = "UserAuthAgg")
public class UserAuthAgg {
    /**
     * 认证ID，由认证标识哈希计算得到
     */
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
     * 认证凭据
     */
    private String authSecret;

    /**
     * 连续失败次数
     */
    private Integer failCount;

    /**
     * 最大失败次数
     */
    private Integer maxFailCount;

    /**
     * 锁定截止时间
     */
    private OffsetDateTime lockUntil;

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

    @EntityCreator
    public UserAuthAgg() {
    }

    @CommandHandler
    public static void handle(CreateUserAuthCommand command, EventAppender eventAppender) {
        UserAuthCreatedEvent event = new UserAuthCreatedEvent();
        event.setAuthId(command.getAuthId());
        event.setUserId(command.getUserId());
        event.setAuthType(command.getAuthType());
        event.setAuthKey(command.getAuthKey());
        event.setAuthSecret(command.getAuthSecret());
        event.setFailCount(command.getFailCount());
        event.setMaxFailCount(command.getMaxFailCount());
        event.setExpireTime(command.getExpireTime());
        event.setCreateTime(command.getCreateTime());
        eventAppender.append(event);
    }

    @CommandHandler
    public void handle(RemoveUserAuthCommand command, EventAppender eventAppender) {
        UserAuthRemovedEvent event = new UserAuthRemovedEvent();
        event.setAuthId(command.getAuthId());
        event.setUserId(command.getUserId());
        event.setRemoveTime(command.getRemoveTime());
        eventAppender.append(event);
    }

    @CommandHandler
    public void handle(EnableUserAuthCommand command, EventAppender eventAppender) {
        UserAuthEnabledEvent event = new UserAuthEnabledEvent();
        event.setAuthId(command.getAuthId());
        event.setUserId(command.getUserId());
        event.setEnableTime(command.getEnableTime());
        eventAppender.append(event);
    }

    @CommandHandler
    public void handle(DisableUserAuthCommand command, EventAppender eventAppender) {
        UserAuthDisabledEvent event = new UserAuthDisabledEvent();
        event.setAuthId(command.getAuthId());
        event.setUserId(command.getUserId());
        event.setDisableTime(command.getDisableTime());
        eventAppender.append(event);
    }

    @CommandHandler
    public void handle(LockUserAuthCommand command, EventAppender eventAppender) {
        UserAuthLockedEvent event = new UserAuthLockedEvent();
        event.setAuthId(command.getAuthId());
        event.setUserId(command.getUserId());
        event.setFailCount(command.getFailCount());
        event.setLockUntil(command.getLockUntil());
        eventAppender.append(event);
    }

    @CommandHandler
    public void handle(UnlockUserAuthCommand command, EventAppender eventAppender) {
        UserAuthUnlockedEvent event = new UserAuthUnlockedEvent();
        event.setAuthId(command.getAuthId());
        event.setUserId(command.getUserId());
        event.setUnlockTime(command.getUnlockTime());
        eventAppender.append(event);
    }

    @EventSourcingHandler
    public void on(UserAuthCreatedEvent event) {
        this.authId = event.getAuthId();
        this.userId = event.getUserId();
        this.authType = event.getAuthType();
        this.authKey = event.getAuthKey();
        this.authSecret = event.getAuthSecret();
        this.failCount = event.getFailCount();
        this.maxFailCount = event.getMaxFailCount();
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
    public void on(UserAuthLockedEvent event) {
        this.authId = event.getAuthId();
        this.status = UserAuthStatus.Projection.of(event).getCode();
        this.failCount = event.getFailCount();
        this.lockUntil = event.getLockUntil();
    }

    @EventSourcingHandler
    public void on(UserAuthUnlockedEvent event) {
        this.authId = event.getAuthId();
        this.status = UserAuthStatus.Projection.of(event).getCode();
        this.failCount = 0;
        this.lockUntil = null;
        this.updateTime = event.getUnlockTime();
    }
}
