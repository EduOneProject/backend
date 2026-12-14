package io.github.eduoneproject.eduone.business.kernel.domain.account.agg;

import io.github.eduoneproject.eduone.business.kernel.domain.account.command.*;
import io.github.eduoneproject.eduone.domain.api.account.consts.AccountChannel;
import io.github.eduoneproject.eduone.domain.api.account.consts.AccountStatus;
import io.github.eduoneproject.eduone.domain.api.account.event.*;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

import java.time.OffsetDateTime;

/**
 * 账户聚合根
 *
 * @author summerain0
 */
@Slf4j
@Aggregate
public class AccountAgg {
    /**
     * 账号ID
     */
    @AggregateIdentifier
    private String id;

    /**
     * 关联用户ID
     */
    private String userId;

    /**
     * 注册渠道
     *
     * @see AccountChannel
     */
    private String channel;

    /**
     * 状态
     *
     * @see AccountStatus
     */
    private String status;

    /**
     * 账号过期时间
     */
    private OffsetDateTime expireTime;

    /**
     * 锁定时间
     */
    private OffsetDateTime lockTime;

    /**
     * 锁定原因
     */
    private String lockReason;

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

    public AccountAgg() {
    }

    @CommandHandler
    public AccountAgg(CreateAccountCommand command) {
        AccountCreatedEvent event = new AccountCreatedEvent();
        event.setId(command.getId());
        event.setUserId(command.getUserId());
        event.setChannel(command.getChannel());
        event.setStatus(command.getStatus());
        event.setExpireTime(command.getExpireTime());
        event.setCreateTime(command.getCreateTime());
        AggregateLifecycle.apply(event);
    }

    @CommandHandler
    public void handle(UpdateAccountCommand command) {
        AccountUpdatedEvent event = new AccountUpdatedEvent();
        event.setId(command.getId());
        event.setUserId(command.getUserId());
        event.setChannel(command.getChannel());
        event.setExpireTime(command.getExpireTime());
        event.setUpdateTime(command.getUpdateTime());
        AggregateLifecycle.apply(event);
    }

    @CommandHandler
    public void handle(DeleteAccountCommand command) {
        AccountDeletedEvent event = new AccountDeletedEvent();
        event.setId(command.getId());
        event.setDeleteTime(command.getDeleteTime());
        AggregateLifecycle.apply(event);
    }

    @CommandHandler
    public void handle(EnableAccountCommand command) {
        AccountEnabledEvent event = new AccountEnabledEvent();
        event.setId(command.getId());
        event.setEnableTime(command.getEnableTime());
        AggregateLifecycle.apply(event);
    }

    @CommandHandler
    public void handle(DisableAccountCommand command) {
        AccountDisabledEvent event = new AccountDisabledEvent();
        event.setId(command.getId());
        event.setDisableTime(command.getDisableTime());
        AggregateLifecycle.apply(event);
    }

    @CommandHandler
    public void handle(LockAccountCommand command) {
        AccountLockedEvent event = new AccountLockedEvent();
        event.setId(command.getId());
        event.setLockTime(command.getLockTime());
        event.setLockReason(command.getLockReason());
        AggregateLifecycle.apply(event);
    }

    @CommandHandler
    public void handle(UnlockAccountCommand command) {
        AccountUnlockedEvent event = new AccountUnlockedEvent();
        event.setId(command.getId());
        event.setUnlockTime(command.getUnlockTime());
        AggregateLifecycle.apply(event);
    }

    @EventSourcingHandler
    public void on(AccountCreatedEvent event) {
        this.id = event.getId();
        this.userId = event.getUserId();
        this.channel = event.getChannel();
        this.status = AccountStatus.Projection.of(event).getCode();
        this.expireTime = event.getExpireTime();
        this.createTime = event.getCreateTime();
        this.updateTime = event.getCreateTime();
        this.deleted = false;
    }

    @EventSourcingHandler
    public void on(AccountUpdatedEvent event) {
        this.id = event.getId();
        this.userId = event.getUserId();
        this.channel = event.getChannel();
        this.expireTime = event.getExpireTime();
        this.updateTime = event.getUpdateTime();
    }

    @EventSourcingHandler
    public void on(AccountDeletedEvent event) {
        this.id = event.getId();
        this.deleted = true;
    }

    @EventSourcingHandler
    public void on(AccountEnabledEvent event) {
        this.id = event.getId();
        this.status = AccountStatus.Projection.of(event).getCode();
    }

    @EventSourcingHandler
    public void on(AccountDisabledEvent event) {
        this.id = event.getId();
        this.status = AccountStatus.Projection.of(event).getCode();
    }

    @EventSourcingHandler
    public void on(AccountLockedEvent event) {
        this.id = event.getId();
        this.status = AccountStatus.Projection.of(event).getCode();
        this.lockTime = event.getLockTime();
        this.lockReason = event.getLockReason();
    }

    @EventSourcingHandler
    public void on(AccountUnlockedEvent event) {
        this.id = event.getId();
        this.status = AccountStatus.Projection.of(event).getCode();
        this.lockTime = null;
        this.lockReason = null;
    }
}
