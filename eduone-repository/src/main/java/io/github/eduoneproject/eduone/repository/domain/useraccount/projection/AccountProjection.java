package io.github.eduoneproject.eduone.repository.domain.useraccount.projection;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import io.github.eduoneproject.eduone.domain.api.account.consts.AccountAuthStatus;
import io.github.eduoneproject.eduone.domain.api.account.consts.AccountStatus;
import io.github.eduoneproject.eduone.domain.api.account.event.*;
import io.github.eduoneproject.eduone.repository.domain.useraccount.pojo.AccountAuthPO;
import io.github.eduoneproject.eduone.repository.domain.useraccount.pojo.AccountPO;
import io.github.eduoneproject.eduone.repository.domain.useraccount.repository.AccountAuthRepository;
import io.github.eduoneproject.eduone.repository.domain.useraccount.repository.AccountRepository;
import lombok.RequiredArgsConstructor;
import org.axonframework.messaging.eventhandling.annotation.EventHandler;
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
    private final AccountAuthRepository accountAuthRepository;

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

    @EventHandler
    public void on(AccountAuthCreatedEvent event) {
        AccountAuthPO entity = new AccountAuthPO();
        entity.setId(event.getAuthId());
        entity.setAccountId(event.getAccountId());
        entity.setAuthType(event.getAuthType());
        entity.setAuthKey(event.getAuthKey());
        entity.setAuthSecret(event.getAuthSecret());
        entity.setFailCount(event.getFailCount());
        entity.setMaxFailCount(event.getMaxFailCount());
        entity.setStatus(AccountAuthStatus.Projection.of(event).getCode());
        entity.setExpireTime(event.getExpireTime());
        entity.setCreateTime(event.getCreateTime());
        entity.setUpdateTime(event.getCreateTime());
        accountAuthRepository.insert(entity);
    }

    @EventHandler
    public void on(AccountAuthRemovedEvent event) {
        accountAuthRepository.deleteById(event.getAuthId());
    }

    @EventHandler
    public void on(AccountAuthEnabledEvent event) {
        AccountAuthPO entity = new AccountAuthPO();
        entity.setId(event.getAuthId());
        entity.setStatus(AccountAuthStatus.Projection.of(event).getCode());
        entity.setUpdateTime(event.getEnableTime());
        accountAuthRepository.updateById(entity);
    }

    @EventHandler
    public void on(AccountAuthDisabledEvent event) {
        AccountAuthPO entity = new AccountAuthPO();
        entity.setId(event.getAuthId());
        entity.setStatus(AccountAuthStatus.Projection.of(event).getCode());
        entity.setUpdateTime(event.getDisableTime());
        accountAuthRepository.updateById(entity);
    }

    @EventHandler
    public void on(AccountAuthLockedEvent event) {
        AccountAuthPO entity = new AccountAuthPO();
        entity.setId(event.getAuthId());
        entity.setStatus(AccountAuthStatus.Projection.of(event).getCode());
        entity.setFailCount(event.getFailCount());
        entity.setLockUntil(event.getLockUntil());
        accountAuthRepository.updateById(entity);
    }

    @EventHandler
    public void on(AccountAuthUnlockedEvent event) {
        LambdaUpdateWrapper<AccountAuthPO> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.eq(AccountAuthPO::getId, event.getAuthId());
        updateWrapper.set(AccountAuthPO::getStatus, AccountAuthStatus.Projection.of(event).getCode());
        updateWrapper.set(AccountAuthPO::getFailCount, 0);
        updateWrapper.set(AccountAuthPO::getLockUntil, null);
        updateWrapper.set(AccountAuthPO::getUpdateTime, event.getUnlockTime());
        accountAuthRepository.update(updateWrapper);
    }
}
