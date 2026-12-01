package io.github.eduoneproject.eduone.repository.domain.useraccount.projection;

import io.github.eduoneproject.eduone.domain.api.user.event.UserCreatedEvent;
import io.github.eduoneproject.eduone.domain.api.user.event.UserDeletedEvent;
import io.github.eduoneproject.eduone.domain.api.user.event.UserUpdatedEvent;
import io.github.eduoneproject.eduone.repository.domain.useraccount.pojo.UserPO;
import io.github.eduoneproject.eduone.repository.domain.useraccount.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.axonframework.messaging.eventhandling.annotation.EventHandler;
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
}
