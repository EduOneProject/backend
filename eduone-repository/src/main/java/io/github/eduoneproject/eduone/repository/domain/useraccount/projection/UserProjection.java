package io.github.eduoneproject.eduone.repository.domain.useraccount.projection;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import io.github.eduoneproject.eduone.domain.api.user.consts.UserAuthStatus;
import io.github.eduoneproject.eduone.domain.api.user.consts.UserStatus;
import io.github.eduoneproject.eduone.domain.api.user.event.UserAuthCreatedEvent;
import io.github.eduoneproject.eduone.domain.api.user.event.UserAuthDisabledEvent;
import io.github.eduoneproject.eduone.domain.api.user.event.UserAuthEnabledEvent;
import io.github.eduoneproject.eduone.domain.api.user.event.UserAuthLockedEvent;
import io.github.eduoneproject.eduone.domain.api.user.event.UserAuthRemovedEvent;
import io.github.eduoneproject.eduone.domain.api.user.event.UserAuthUnlockedEvent;
import io.github.eduoneproject.eduone.domain.api.user.event.UserAuthUpdatedEvent;
import io.github.eduoneproject.eduone.domain.api.user.event.UserCreatedEvent;
import io.github.eduoneproject.eduone.domain.api.user.event.UserDeletedEvent;
import io.github.eduoneproject.eduone.domain.api.user.event.UserDisabledEvent;
import io.github.eduoneproject.eduone.domain.api.user.event.UserEnabledEvent;
import io.github.eduoneproject.eduone.domain.api.user.event.UserUpdatedEvent;
import io.github.eduoneproject.eduone.repository.domain.useraccount.pojo.UserAuthPO;
import io.github.eduoneproject.eduone.repository.domain.useraccount.pojo.UserPO;
import io.github.eduoneproject.eduone.repository.domain.useraccount.repository.UserAuthRepository;
import io.github.eduoneproject.eduone.repository.domain.useraccount.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Component;

/**
 * 用户投影
 *
 * @author summerain0
 */
@RequiredArgsConstructor
@Component
public class UserProjection {
    private final UserRepository userRepository;
    private final UserAuthRepository userAuthRepository;

    @EventHandler
    public void on(UserCreatedEvent event) {
        UserPO entity = new UserPO();
        entity.setId(event.getId());
        entity.setUserNo(event.getUserNo());
        entity.setPersonId(event.getPersonId());
        entity.setUserName(event.getUserName());
        entity.setAvatar(event.getAvatar());
        entity.setStatus(event.getStatus());
        entity.setCreateTime(event.getCreateTime());
        entity.setUpdateTime(event.getCreateTime());
        entity.setDeleted(false);
        userRepository.insert(entity);
    }

    @EventHandler
    public void on(UserUpdatedEvent event) {
        UserPO entity = new UserPO();
        entity.setId(event.getId());
        entity.setUserNo(event.getUserNo());
        entity.setPersonId(event.getPersonId());
        entity.setUserName(event.getUserName());
        entity.setAvatar(event.getAvatar());
        entity.setStatus(event.getStatus());
        entity.setUpdateTime(event.getUpdateTime());
        userRepository.updateById(entity);
    }

    @EventHandler
    public void on(UserDeletedEvent event) {
        UserPO entity = new UserPO();
        entity.setId(event.getId());
        entity.setDeleted(true);
        userRepository.updateById(entity);
    }

    @EventHandler
    public void on(UserEnabledEvent event) {
        UserPO entity = new UserPO();
        entity.setId(event.getId());
        entity.setStatus(UserStatus.Projection.of(event).getCode());
        entity.setUpdateTime(event.getEnableTime());
        userRepository.updateById(entity);
    }

    @EventHandler
    public void on(UserDisabledEvent event) {
        UserPO entity = new UserPO();
        entity.setId(event.getId());
        entity.setStatus(UserStatus.Projection.of(event).getCode());
        entity.setUpdateTime(event.getDisableTime());
        userRepository.updateById(entity);
    }

    @EventHandler
    public void on(UserAuthCreatedEvent event) {
        UserAuthPO entity = new UserAuthPO();
        entity.setId(event.getAuthId());
        entity.setUserId(event.getUserId());
        entity.setAuthType(event.getAuthType());
        entity.setAuthKey(event.getAuthKey());
        entity.setAuthSecret(event.getAuthSecret());
        entity.setFailCount(event.getFailCount());
        entity.setMaxFailCount(event.getMaxFailCount());
        entity.setStatus(UserAuthStatus.Projection.of(event).getCode());
        entity.setExpireTime(event.getExpireTime());
        entity.setCreateTime(event.getCreateTime());
        entity.setUpdateTime(event.getCreateTime());
        userAuthRepository.insert(entity);
    }

    @EventHandler
    public void on(UserAuthRemovedEvent event) {
        userAuthRepository.deleteById(event.getAuthId());
    }

    @EventHandler
    public void on(UserAuthEnabledEvent event) {
        UserAuthPO entity = new UserAuthPO();
        entity.setId(event.getAuthId());
        entity.setStatus(UserAuthStatus.Projection.of(event).getCode());
        entity.setUpdateTime(event.getEnableTime());
        userAuthRepository.updateById(entity);
    }

    @EventHandler
    public void on(UserAuthDisabledEvent event) {
        UserAuthPO entity = new UserAuthPO();
        entity.setId(event.getAuthId());
        entity.setStatus(UserAuthStatus.Projection.of(event).getCode());
        entity.setUpdateTime(event.getDisableTime());
        userAuthRepository.updateById(entity);
    }

    @EventHandler
    public void on(UserAuthLockedEvent event) {
        UserAuthPO entity = new UserAuthPO();
        entity.setId(event.getAuthId());
        entity.setStatus(UserAuthStatus.Projection.of(event).getCode());
        entity.setFailCount(event.getFailCount());
        entity.setLockUntil(event.getLockUntil());
        userAuthRepository.updateById(entity);
    }

    @EventHandler
    public void on(UserAuthUnlockedEvent event) {
        LambdaUpdateWrapper<UserAuthPO> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.eq(UserAuthPO::getId, event.getAuthId());
        updateWrapper.set(UserAuthPO::getStatus, UserAuthStatus.Projection.of(event).getCode());
        updateWrapper.set(UserAuthPO::getFailCount, 0);
        updateWrapper.set(UserAuthPO::getLockUntil, null);
        updateWrapper.set(UserAuthPO::getUpdateTime, event.getUnlockTime());
        userAuthRepository.update(updateWrapper);
    }

    @EventHandler
    public void on(UserAuthUpdatedEvent event) {
        UserAuthPO entity = new UserAuthPO();
        entity.setId(event.getAuthId());
        entity.setAuthSecret(event.getAuthSecret());
        entity.setUpdateTime(event.getUpdateTime());
        userAuthRepository.updateById(entity);
    }
}
