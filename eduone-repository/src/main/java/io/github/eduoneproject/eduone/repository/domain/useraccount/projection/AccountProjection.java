package io.github.eduoneproject.eduone.repository.domain.useraccount.projection;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import io.github.eduoneproject.eduone.domain.api.account.consts.AccountStatus;
import io.github.eduoneproject.eduone.domain.api.account.event.*;
import io.github.eduoneproject.eduone.repository.domain.useraccount.pojo.AccountPO;
import io.github.eduoneproject.eduone.repository.domain.useraccount.repository.AccountRepository;
import lombok.RequiredArgsConstructor;
import org.axonframework.messaging.eventhandling.annotation.EventHandler;
import org.springframework.stereotype.Component;

/**
 * 账号投影
 *
 * @author summerain0
 */
@RequiredArgsConstructor
@Component
public class AccountProjection {
    private final AccountRepository accountRepository;

    @EventHandler
    public void on(AccountCreatedEvent event) {
        AccountPO entity = new AccountPO();
        entity.setId(event.getId());
        entity.setUserId(event.getUserId());
        entity.setChannel(event.getChannel());
        entity.setStatus(event.getStatus());
        entity.setExpireTime(event.getExpireTime());
        entity.setCreateTime(event.getCreateTime());
        entity.setUpdateTime(event.getCreateTime());
        entity.setDeleted(false);
        accountRepository.insert(entity);
    }

    @EventHandler
    public void on(AccountUpdatedEvent event) {
        AccountPO entity = new AccountPO();
        entity.setId(event.getId());
        entity.setUserId(event.getUserId());
        entity.setChannel(event.getChannel());
        entity.setExpireTime(event.getExpireTime());
        entity.setUpdateTime(event.getUpdateTime());
        accountRepository.updateById(entity);
    }

    @EventHandler
    public void on(AccountDeletedEvent event) {
        AccountPO entity = new AccountPO();
        entity.setId(event.getId());
        entity.setDeleted(true);
        accountRepository.updateById(entity);
    }

    @EventHandler
    public void on(AccountEnabledEvent event) {
        AccountPO entity = new AccountPO();
        entity.setId(event.getId());
        entity.setStatus(AccountStatus.Projection.of(event).getCode());
        accountRepository.updateById(entity);
    }

    @EventHandler
    public void on(AccountDisabledEvent event) {
        AccountPO entity = new AccountPO();
        entity.setId(event.getId());
        entity.setStatus(AccountStatus.Projection.of(event).getCode());
        accountRepository.updateById(entity);
    }

    @EventHandler
    public void on(AccountLockedEvent event) {
        AccountPO entity = new AccountPO();
        entity.setId(event.getId());
        entity.setStatus(AccountStatus.Projection.of(event).getCode());
        entity.setLockTime(event.getLockTime());
        entity.setLockReason(event.getLockReason());
        accountRepository.updateById(entity);
    }

    @EventHandler
    public void on(AccountUnlockedEvent event) {
        LambdaUpdateWrapper<AccountPO> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.eq(AccountPO::getId, event.getId());
        updateWrapper.set(AccountPO::getStatus, AccountStatus.Projection.of(event).getCode());
        updateWrapper.set(AccountPO::getLockTime, null);
        updateWrapper.set(AccountPO::getLockReason, null);
        accountRepository.update(updateWrapper);
    }
}
