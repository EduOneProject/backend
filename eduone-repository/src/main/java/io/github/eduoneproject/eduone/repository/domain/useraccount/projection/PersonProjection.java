package io.github.eduoneproject.eduone.repository.domain.useraccount.projection;

import io.github.eduoneproject.eduone.domain.api.person.event.PersonCreatedEvent;
import io.github.eduoneproject.eduone.domain.api.person.event.PersonDeletedEvent;
import io.github.eduoneproject.eduone.domain.api.person.event.PersonUpdatedEvent;
import io.github.eduoneproject.eduone.repository.domain.useraccount.pojo.PersonPO;
import io.github.eduoneproject.eduone.repository.domain.useraccount.repository.PersonRepository;
import io.github.eduoneproject.eduone.repository.util.EventMessageUtils;
import lombok.RequiredArgsConstructor;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.eventhandling.EventMessage;
import org.springframework.stereotype.Component;

/**
 * 人员投影
 *
 * @author summerain0
 */
@RequiredArgsConstructor
@Component
public class PersonProjection {
    private final PersonRepository personRepository;

    @EventHandler
    public void on(PersonCreatedEvent event, EventMessage<?> eventMessage) {
        String operatorUserId = EventMessageUtils.resolveOperatorUserId(eventMessage);
        PersonPO entity = new PersonPO();
        entity.setId(event.getId());
        entity.setPersonNo(event.getPersonNo());
        entity.setRealName(event.getRealName());
        entity.setNickName(event.getNickName());
        entity.setIdCardType(event.getIdCardType());
        entity.setIdCard(event.getIdCard());
        entity.setGender(event.getGender());
        entity.setPhoneNumber(event.getPhoneNumber());
        entity.setEmail(event.getEmail());
        entity.setRemark(event.getRemark());
        entity.setCreateTime(event.getCreateTime());
        entity.setCreateUserId(operatorUserId);
        entity.setUpdateTime(event.getCreateTime());
        entity.setUpdateUserId(operatorUserId);
        entity.setDeleted(false);
        personRepository.insert(entity);
    }

    @EventHandler
    public void on(PersonUpdatedEvent event, EventMessage<?> eventMessage) {
        String operatorUserId = EventMessageUtils.resolveOperatorUserId(eventMessage);
        PersonPO entity = new PersonPO();
        entity.setId(event.getId());
        entity.setPersonNo(event.getPersonNo());
        entity.setRealName(event.getRealName());
        entity.setNickName(event.getNickName());
        entity.setIdCardType(event.getIdCardType());
        entity.setIdCard(event.getIdCard());
        entity.setGender(event.getGender());
        entity.setPhoneNumber(event.getPhoneNumber());
        entity.setEmail(event.getEmail());
        entity.setRemark(event.getRemark());
        entity.setUpdateTime(event.getUpdateTime());
        entity.setUpdateUserId(operatorUserId);
        personRepository.updateById(entity);
    }

    @EventHandler
    public void on(PersonDeletedEvent event, EventMessage<?> eventMessage) {
        String operatorUserId = EventMessageUtils.resolveOperatorUserId(eventMessage);
        PersonPO entity = new PersonPO();
        entity.setId(event.getId());
        entity.setDeleted(true);
        entity.setUpdateUserId(operatorUserId);
        entity.setUpdateTime(event.getDeleteTime());
        personRepository.updateById(entity);
    }
}
