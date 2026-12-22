package io.github.eduoneproject.eduone.repository.domain.useraccount.projection;

import io.github.eduoneproject.eduone.domain.api.user.consts.UserAuthStatus;
import io.github.eduoneproject.eduone.domain.api.user.consts.UserStatus;
import io.github.eduoneproject.eduone.domain.api.user.event.*;
import io.github.eduoneproject.eduone.repository.domain.useraccount.pojo.UserAuthPO;
import io.github.eduoneproject.eduone.repository.domain.useraccount.pojo.UserPO;
import io.github.eduoneproject.eduone.repository.domain.useraccount.repository.UserAuthRepository;
import io.github.eduoneproject.eduone.repository.domain.useraccount.repository.UserRepository;
import io.github.eduoneproject.eduone.repository.util.EventMessageUtils;
import lombok.RequiredArgsConstructor;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.eventhandling.EventMessage;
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
    public void on(UserCreatedEvent event, EventMessage<?> eventMessage) {
        String operatorUserId = EventMessageUtils.resolveOperatorUserId(eventMessage);
        UserPO entity = new UserPO();
        entity.setId(event.getId());
        entity.setUserNo(event.getUserNo());
        entity.setPersonId(event.getPersonId());
        entity.setUserName(event.getUserName());
        entity.setAvatar(event.getAvatar());
        entity.setStatus(event.getStatus());
        entity.setCreateTime(event.getCreateTime());
        entity.setCreateUserId(operatorUserId);
        entity.setUpdateTime(event.getCreateTime());
        entity.setUpdateUserId(operatorUserId);
        entity.setDeleted(false);
        userRepository.insert(entity);
    }

    @EventHandler
    public void on(UserUpdatedEvent event, EventMessage<?> eventMessage) {
        String operatorUserId = EventMessageUtils.resolveOperatorUserId(eventMessage);
        UserPO entity = new UserPO();
        entity.setId(event.getId());
        entity.setUserNo(event.getUserNo());
        entity.setPersonId(event.getPersonId());
        entity.setUserName(event.getUserName());
        entity.setAvatar(event.getAvatar());
        entity.setStatus(event.getStatus());
        entity.setUpdateTime(event.getUpdateTime());
        entity.setUpdateUserId(operatorUserId);
        userRepository.updateById(entity);
    }

    @EventHandler
    public void on(UserDeletedEvent event, EventMessage<?> eventMessage) {
        String operatorUserId = EventMessageUtils.resolveOperatorUserId(eventMessage);
        UserPO entity = new UserPO();
        entity.setId(event.getId());
        entity.setDeleted(true);
        entity.setUpdateUserId(operatorUserId);
        entity.setUpdateTime(event.getDeleteTime());
        userRepository.updateById(entity);
    }

    @EventHandler
    public void on(UserEnabledEvent event, EventMessage<?> eventMessage) {
        String operatorUserId = EventMessageUtils.resolveOperatorUserId(eventMessage);
        UserPO entity = new UserPO();
        entity.setId(event.getId());
        entity.setStatus(UserStatus.Projection.of(event).getCode());
        entity.setUpdateTime(event.getEnableTime());
        entity.setUpdateUserId(operatorUserId);
        userRepository.updateById(entity);
    }

    @EventHandler
    public void on(UserDisabledEvent event, EventMessage<?> eventMessage) {
        String operatorUserId = EventMessageUtils.resolveOperatorUserId(eventMessage);
        UserPO entity = new UserPO();
        entity.setId(event.getId());
        entity.setStatus(UserStatus.Projection.of(event).getCode());
        entity.setUpdateTime(event.getDisableTime());
        entity.setUpdateUserId(operatorUserId);
        userRepository.updateById(entity);
    }

    @EventHandler
    public void on(UserAuthCreatedEvent event) {
        UserAuthPO entity = new UserAuthPO();
        entity.setId(event.getAuthId());
        entity.setUserId(event.getUserId());
        entity.setAuthType(event.getAuthType());
        entity.setAuthKey(event.getAuthKey());
        entity.setAuthKeyType(event.getAuthKeyType());
        entity.setAuthSecret(event.getAuthSecret());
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
    public void on(UserAuthUpdatedEvent event) {
        UserAuthPO entity = new UserAuthPO();
        entity.setId(event.getAuthId());
        entity.setAuthSecret(event.getAuthSecret());
        entity.setUpdateTime(event.getUpdateTime());
        userAuthRepository.updateById(entity);
    }
}
