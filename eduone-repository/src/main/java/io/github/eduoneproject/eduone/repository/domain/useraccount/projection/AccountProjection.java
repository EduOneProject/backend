package io.github.eduoneproject.eduone.repository.domain.useraccount.projection;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import io.github.eduoneproject.eduone.domain.api.account.consts.AccountStatus;
import io.github.eduoneproject.eduone.domain.api.account.event.*;
import io.github.eduoneproject.eduone.repository.domain.useraccount.pojo.AccountPO;
import io.github.eduoneproject.eduone.repository.domain.useraccount.repository.AccountRepository;
import io.github.eduoneproject.eduone.repository.util.EventMessageUtils;
import lombok.RequiredArgsConstructor;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.eventhandling.EventMessage;
import org.springframework.stereotype.Component;

/**
 * 账户投影
 *
 * @author summerain0
 */
@RequiredArgsConstructor
@Component
public class AccountProjection {
    private final AccountRepository accountRepository;

    @EventHandler
    public void on(AccountCreatedEvent event, EventMessage<?> eventMessage) {
        String operatorUserId = EventMessageUtils.resolveOperatorUserId(eventMessage);
        AccountPO entity = new AccountPO();
        entity.setId(event.getId());
        entity.setUserId(event.getUserId());
        entity.setChannel(event.getChannel());
        entity.setStatus(event.getStatus());
        entity.setExpireTime(event.getExpireTime());
        entity.setCreateTime(event.getCreateTime());
        entity.setCreateUserId(operatorUserId);
        entity.setUpdateTime(event.getCreateTime());
        entity.setUpdateUserId(operatorUserId);
        entity.setDeleted(false);
        accountRepository.insert(entity);
    }

    @EventHandler
    public void on(AccountUpdatedEvent event, EventMessage<?> eventMessage) {
        String operatorUserId = EventMessageUtils.resolveOperatorUserId(eventMessage);
        AccountPO entity = new AccountPO();
        entity.setId(event.getId());
        entity.setUserId(event.getUserId());
        entity.setChannel(event.getChannel());
        entity.setExpireTime(event.getExpireTime());
        entity.setUpdateTime(event.getUpdateTime());
        entity.setUpdateUserId(operatorUserId);
        accountRepository.updateById(entity);
    }

    @EventHandler
    public void on(AccountDeletedEvent event, EventMessage<?> eventMessage) {
        String operatorUserId = EventMessageUtils.resolveOperatorUserId(eventMessage);
        AccountPO entity = new AccountPO();
        entity.setId(event.getId());
        entity.setDeleted(true);
        entity.setUpdateUserId(operatorUserId);
        entity.setUpdateTime(event.getDeleteTime());
        accountRepository.updateById(entity);
    }

    @EventHandler
    public void on(AccountEnabledEvent event, EventMessage<?> eventMessage) {
        String operatorUserId = EventMessageUtils.resolveOperatorUserId(eventMessage);
        AccountPO entity = new AccountPO();
        entity.setId(event.getId());
        entity.setUpdateUserId(operatorUserId);
        entity.setStatus(AccountStatus.Projection.of(event).getCode());
        accountRepository.updateById(entity);
    }

    @EventHandler
    public void on(AccountDisabledEvent event, EventMessage<?> eventMessage) {
        String operatorUserId = EventMessageUtils.resolveOperatorUserId(eventMessage);
        AccountPO entity = new AccountPO();
        entity.setId(event.getId());
        entity.setStatus(AccountStatus.Projection.of(event).getCode());
        entity.setUpdateUserId(operatorUserId);
        accountRepository.updateById(entity);
    }

    @EventHandler
    public void on(AccountLockedEvent event, EventMessage<?> eventMessage) {
        String operatorUserId = EventMessageUtils.resolveOperatorUserId(eventMessage);
        AccountPO entity = new AccountPO();
        entity.setId(event.getId());
        entity.setStatus(AccountStatus.Projection.of(event).getCode());
        entity.setLockTime(event.getLockTime());
        entity.setLockReason(event.getLockReason());
        entity.setUpdateUserId(operatorUserId);
        accountRepository.updateById(entity);
    }

    @EventHandler
    public void on(AccountUnlockedEvent event, EventMessage<?> eventMessage) {
        String operatorUserId = EventMessageUtils.resolveOperatorUserId(eventMessage);
        LambdaUpdateWrapper<AccountPO> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.eq(AccountPO::getId, event.getId());
        updateWrapper.set(AccountPO::getStatus, AccountStatus.Projection.of(event).getCode());
        updateWrapper.set(AccountPO::getLockTime, null);
        updateWrapper.set(AccountPO::getLockReason, null);
        updateWrapper.set(AccountPO::getUpdateUserId, operatorUserId);
        accountRepository.update(updateWrapper);
    }
}
