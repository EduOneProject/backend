package io.github.eduoneproject.eduone.business.kernel.domain.account.agg;

import io.github.eduoneproject.eduone.business.kernel.domain.account.command.CreateAccountAuthCommand;
import io.github.eduoneproject.eduone.business.kernel.domain.account.command.DisableAccountAuthCommand;
import io.github.eduoneproject.eduone.business.kernel.domain.account.command.EnableAccountAuthCommand;
import io.github.eduoneproject.eduone.business.kernel.domain.account.command.LockAccountAuthCommand;
import io.github.eduoneproject.eduone.business.kernel.domain.account.command.RemoveAccountAuthCommand;
import io.github.eduoneproject.eduone.business.kernel.domain.account.command.UnlockAccountAuthCommand;
import io.github.eduoneproject.eduone.domain.api.account.consts.AccountAuthStatus;
import io.github.eduoneproject.eduone.domain.api.account.event.AccountAuthCreatedEvent;
import io.github.eduoneproject.eduone.domain.api.account.event.AccountAuthDisabledEvent;
import io.github.eduoneproject.eduone.domain.api.account.event.AccountAuthEnabledEvent;
import io.github.eduoneproject.eduone.domain.api.account.event.AccountAuthLockedEvent;
import io.github.eduoneproject.eduone.domain.api.account.event.AccountAuthRemovedEvent;
import io.github.eduoneproject.eduone.domain.api.account.event.AccountAuthUnlockedEvent;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.eventsourcing.annotation.EventSourcingHandler;
import org.axonframework.eventsourcing.annotation.reflection.EntityCreator;
import org.axonframework.extension.spring.stereotype.EventSourced;
import org.axonframework.messaging.commandhandling.annotation.CommandHandler;
import org.axonframework.messaging.eventhandling.gateway.EventAppender;

import java.time.OffsetDateTime;

/**
 * 账号认证聚合根
 *
 * @author summerain0
 */
@Slf4j
@EventSourced(tagKey = "AccountAuthAgg")
public class AccountAuthAgg {
    /**
     * 认证ID，由认证标识哈希计算得到
     */
    private String authId;

    /**
     * 账号ID
     */
    private String accountId;

    /**
     * 认证类型
     *
     * @see io.github.eduoneproject.eduone.domain.api.account.consts.AccountAuthType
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
     * @see AccountAuthStatus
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
    public AccountAuthAgg() {
    }

    @CommandHandler
    public static void handle(CreateAccountAuthCommand command, EventAppender eventAppender) {
        AccountAuthCreatedEvent event = new AccountAuthCreatedEvent();
        event.setAuthId(command.getAuthId());
        event.setAccountId(command.getAccountId());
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
    public void handle(RemoveAccountAuthCommand command, EventAppender eventAppender) {
        AccountAuthRemovedEvent event = new AccountAuthRemovedEvent();
        event.setAuthId(command.getAuthId());
        event.setAccountId(command.getAccountId());
        event.setRemoveTime(command.getRemoveTime());
        eventAppender.append(event);
    }

    @CommandHandler
    public void handle(EnableAccountAuthCommand command, EventAppender eventAppender) {
        AccountAuthEnabledEvent event = new AccountAuthEnabledEvent();
        event.setAuthId(command.getAuthId());
        event.setAccountId(command.getAccountId());
        event.setEnableTime(command.getEnableTime());
        eventAppender.append(event);
    }

    @CommandHandler
    public void handle(DisableAccountAuthCommand command, EventAppender eventAppender) {
        AccountAuthDisabledEvent event = new AccountAuthDisabledEvent();
        event.setAuthId(command.getAuthId());
        event.setAccountId(command.getAccountId());
        event.setDisableTime(command.getDisableTime());
        eventAppender.append(event);
    }

    @CommandHandler
    public void handle(LockAccountAuthCommand command, EventAppender eventAppender) {
        AccountAuthLockedEvent event = new AccountAuthLockedEvent();
        event.setAuthId(command.getAuthId());
        event.setAccountId(command.getAccountId());
        event.setFailCount(command.getFailCount());
        event.setLockUntil(command.getLockUntil());
        eventAppender.append(event);
    }

    @CommandHandler
    public void handle(UnlockAccountAuthCommand command, EventAppender eventAppender) {
        AccountAuthUnlockedEvent event = new AccountAuthUnlockedEvent();
        event.setAuthId(command.getAuthId());
        event.setAccountId(command.getAccountId());
        event.setUnlockTime(command.getUnlockTime());
        eventAppender.append(event);
    }

    @EventSourcingHandler
    public void on(AccountAuthCreatedEvent event) {
        this.authId = event.getAuthId();
        this.accountId = event.getAccountId();
        this.authType = event.getAuthType();
        this.authKey = event.getAuthKey();
        this.authSecret = event.getAuthSecret();
        this.failCount = event.getFailCount();
        this.maxFailCount = event.getMaxFailCount();
        this.status = AccountAuthStatus.Projection.of(event).getCode();
        this.expireTime = event.getExpireTime();
        this.createTime = event.getCreateTime();
        this.updateTime = event.getCreateTime();
        this.removed = false;
    }

    @EventSourcingHandler
    public void on(AccountAuthRemovedEvent event) {
        this.authId = event.getAuthId();
        this.accountId = event.getAccountId();
        this.removed = true;
    }

    @EventSourcingHandler
    public void on(AccountAuthEnabledEvent event) {
        this.authId = event.getAuthId();
        this.status = AccountAuthStatus.Projection.of(event).getCode();
        this.updateTime = event.getEnableTime();
    }

    @EventSourcingHandler
    public void on(AccountAuthDisabledEvent event) {
        this.authId = event.getAuthId();
        this.status = AccountAuthStatus.Projection.of(event).getCode();
        this.updateTime = event.getDisableTime();
    }

    @EventSourcingHandler
    public void on(AccountAuthLockedEvent event) {
        this.authId = event.getAuthId();
        this.status = AccountAuthStatus.Projection.of(event).getCode();
        this.failCount = event.getFailCount();
        this.lockUntil = event.getLockUntil();
    }

    @EventSourcingHandler
    public void on(AccountAuthUnlockedEvent event) {
        this.authId = event.getAuthId();
        this.status = AccountAuthStatus.Projection.of(event).getCode();
        this.failCount = 0;
        this.lockUntil = null;
        this.updateTime = event.getUnlockTime();
    }
}
