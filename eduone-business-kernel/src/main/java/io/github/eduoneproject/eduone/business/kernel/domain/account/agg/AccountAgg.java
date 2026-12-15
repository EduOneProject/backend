package io.github.eduoneproject.eduone.business.kernel.domain.account.agg;

import io.github.eduoneproject.eduone.business.kernel.domain.account.command.*;
import io.github.eduoneproject.eduone.common.util.IdUtils;
import io.github.eduoneproject.eduone.domain.api.account.consts.AccountChannel;
import io.github.eduoneproject.eduone.domain.api.account.consts.AccountRoleStatus;
import io.github.eduoneproject.eduone.domain.api.account.consts.AccountStatus;
import io.github.eduoneproject.eduone.domain.api.account.event.*;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;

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

    /**
     * 账号角色关联信息，key为角色ID
     *
     * @see AccountRoleStatus
     */
    private final Map<String, AccountRoleState> accountRoles = new HashMap<>();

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

    @CommandHandler
    public void handle(GrantAccountRoleCommand command) {
        if (accountRoles.containsKey(command.getRoleId())) {
            log.info("账号已拥有该角色，忽略重复授权命令，accountId={}, roleId={}", command.getId(), command.getRoleId());
            return;
        }
        AccountRoleGrantedEvent event = new AccountRoleGrantedEvent();
        event.setId(IdUtils.simpleUuid());
        event.setAccountId(command.getId());
        event.setRoleId(command.getRoleId());
        event.setGrantTime(command.getGrantTime());
        event.setExpireTime(command.getExpireTime());
        AggregateLifecycle.apply(event);
    }

    @CommandHandler
    public void handle(RevokeAccountRoleCommand command) {
        AccountRoleState accountRole = accountRoles.get(command.getRoleId());
        if (accountRole == null) {
            log.warn("账号未拥有该角色，忽略取消授权命令，accountId={}, roleId={}", command.getId(), command.getRoleId());
            return;
        }
        AccountRoleRevokedEvent event = new AccountRoleRevokedEvent();
        event.setId(accountRole.getId());
        event.setAccountId(command.getId());
        event.setRoleId(command.getRoleId());
        event.setRevokeTime(command.getRevokeTime());
        AggregateLifecycle.apply(event);
    }

    @CommandHandler
    public void handle(EnableAccountRoleCommand command) {
        AccountRoleState accountRole = accountRoles.get(command.getRoleId());
        if (accountRole == null) {
            log.warn("账号未拥有该角色，忽略启用角色命令，accountId={}, roleId={}", command.getId(), command.getRoleId());
            return;
        }
        AccountRoleEnabledEvent event = new AccountRoleEnabledEvent();
        event.setId(accountRole.getId());
        event.setAccountId(command.getId());
        event.setRoleId(command.getRoleId());
        event.setEnableTime(command.getEnableTime());
        AggregateLifecycle.apply(event);
    }

    @CommandHandler
    public void handle(DisableAccountRoleCommand command) {
        AccountRoleState accountRole = accountRoles.get(command.getRoleId());
        if (accountRole == null) {
            log.warn("账号未拥有该角色，忽略停用角色命令，accountId={}, roleId={}", command.getId(), command.getRoleId());
            return;
        }
        AccountRoleDisabledEvent event = new AccountRoleDisabledEvent();
        event.setId(accountRole.getId());
        event.setAccountId(command.getId());
        event.setRoleId(command.getRoleId());
        event.setDisableTime(command.getDisableTime());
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

    @EventSourcingHandler
    public void on(AccountRoleGrantedEvent event) {
        AccountRoleState accountRole = new AccountRoleState();
        accountRole.setId(event.getId());
        accountRole.setRoleId(event.getRoleId());
        accountRole.setStatus(AccountRoleStatus.Projection.of(event).getCode());
        this.accountRoles.put(event.getRoleId(), accountRole);
    }

    @EventSourcingHandler
    public void on(AccountRoleRevokedEvent event) {
        this.accountRoles.remove(event.getRoleId());
    }

    @EventSourcingHandler
    public void on(AccountRoleEnabledEvent event) {
        AccountRoleState accountRole = this.accountRoles.get(event.getRoleId());
        if (accountRole != null) {
            accountRole.setStatus(AccountRoleStatus.Projection.of(event).getCode());
        }
    }

    @EventSourcingHandler
    public void on(AccountRoleDisabledEvent event) {
        AccountRoleState accountRole = this.accountRoles.get(event.getRoleId());
        if (accountRole != null) {
            accountRole.setStatus(AccountRoleStatus.Projection.of(event).getCode());
        }
    }

    /**
     * 账号角色关联状态
     */
    @Data
    private static class AccountRoleState {
        /**
         * 账号角色ID
         */
        private String id;

        /**
         * 角色ID
         */
        private String roleId;

        /**
         * 状态
         *
         * @see AccountRoleStatus
         */
        private String status;
    }
}
