package io.github.eduoneproject.eduone.repository.domain.useraccount.projection;

import io.github.eduoneproject.eduone.domain.api.person.event.PersonCreatedEvent;
import io.github.eduoneproject.eduone.domain.api.person.event.PersonDeletedEvent;
import io.github.eduoneproject.eduone.domain.api.person.event.PersonUpdatedEvent;
import io.github.eduoneproject.eduone.repository.domain.useraccount.pojo.PersonPO;
import io.github.eduoneproject.eduone.repository.domain.useraccount.repository.PersonRepository;
import lombok.RequiredArgsConstructor;
import org.axonframework.eventhandling.EventHandler;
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
    public void on(PersonCreatedEvent event) {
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
        entity.setUpdateTime(event.getCreateTime());
        entity.setDeleted(false);
        personRepository.insert(entity);
    }

    @EventHandler
    public void on(PersonUpdatedEvent event) {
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
        personRepository.updateById(entity);
    }

    @EventHandler
    public void on(PersonDeletedEvent event) {
        PersonPO entity = new PersonPO();
        entity.setId(event.getId());
        entity.setDeleted(true);
        personRepository.updateById(entity);
    }
}
