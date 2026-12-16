package io.github.eduoneproject.eduone.business.kernel.domain.person.agg;

import io.github.eduoneproject.eduone.business.kernel.domain.person.command.CreatePersonCommand;
import io.github.eduoneproject.eduone.business.kernel.domain.person.command.DeletePersonCommand;
import io.github.eduoneproject.eduone.business.kernel.domain.person.command.UpdatePersonCommand;
import io.github.eduoneproject.eduone.domain.api.person.event.PersonCreatedEvent;
import io.github.eduoneproject.eduone.domain.api.person.event.PersonDeletedEvent;
import io.github.eduoneproject.eduone.domain.api.person.event.PersonUpdatedEvent;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

import java.time.OffsetDateTime;

/**
 * 人员聚合根
 *
 * @author summerain0
 */
@Slf4j
@Aggregate
public class PersonAgg {
    /**
     * 人员ID
     */
    @AggregateIdentifier
    private String id;

    /**
     * 人员编号
     */
    private String personNo;

    /**
     * 真实姓名
     */
    private String realName;

    /**
     * 昵称
     */
    private String nickName;

    /**
     * 证件类型
     *
     * @see io.github.eduoneproject.eduone.domain.api.person.consts.IdCardType
     */
    private String idCardType;

    /**
     * 证件号
     */
    private String idCard;

    /**
     * 性别
     *
     * @see io.github.eduoneproject.eduone.domain.api.person.consts.Gender
     */
    private String gender;

    /**
     * 手机号
     */
    private String phoneNumber;

    /**
     * 邮箱
     */
    private String email;

    /**
     * 备注
     */
    private String remark;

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

    public PersonAgg() {
    }

    @CommandHandler
    public PersonAgg(CreatePersonCommand command) {
        PersonCreatedEvent event = new PersonCreatedEvent();
        event.setId(command.getId());
        event.setPersonNo(command.getPersonNo());
        event.setRealName(command.getRealName());
        event.setNickName(command.getNickName());
        event.setIdCardType(command.getIdCardType());
        event.setIdCard(command.getIdCard());
        event.setGender(command.getGender());
        event.setPhoneNumber(command.getPhoneNumber());
        event.setEmail(command.getEmail());
        event.setRemark(command.getRemark());
        event.setCreateTime(command.getCreateTime());
        AggregateLifecycle.apply(event);
    }

    @CommandHandler
    public void handle(UpdatePersonCommand command) {
        PersonUpdatedEvent event = new PersonUpdatedEvent();
        event.setId(command.getId());
        event.setPersonNo(command.getPersonNo());
        event.setRealName(command.getRealName());
        event.setNickName(command.getNickName());
        event.setIdCardType(command.getIdCardType());
        event.setIdCard(command.getIdCard());
        event.setGender(command.getGender());
        event.setPhoneNumber(command.getPhoneNumber());
        event.setEmail(command.getEmail());
        event.setRemark(command.getRemark());
        event.setUpdateTime(command.getUpdateTime());
        AggregateLifecycle.apply(event);
    }

    @CommandHandler
    public void handle(DeletePersonCommand command) {
        PersonDeletedEvent event = new PersonDeletedEvent();
        event.setId(command.getId());
        event.setDeleteTime(command.getDeleteTime());
        AggregateLifecycle.apply(event);
    }

    @EventSourcingHandler
    public void on(PersonCreatedEvent event) {
        this.id = event.getId();
        this.personNo = event.getPersonNo();
        this.realName = event.getRealName();
        this.nickName = event.getNickName();
        this.idCardType = event.getIdCardType();
        this.idCard = event.getIdCard();
        this.gender = event.getGender();
        this.phoneNumber = event.getPhoneNumber();
        this.email = event.getEmail();
        this.remark = event.getRemark();
        this.createTime = event.getCreateTime();
        this.updateTime = event.getCreateTime();
        this.deleted = false;
    }

    @EventSourcingHandler
    public void on(PersonUpdatedEvent event) {
        this.id = event.getId();
        this.personNo = event.getPersonNo();
        this.realName = event.getRealName();
        this.nickName = event.getNickName();
        this.idCardType = event.getIdCardType();
        this.idCard = event.getIdCard();
        this.gender = event.getGender();
        this.phoneNumber = event.getPhoneNumber();
        this.email = event.getEmail();
        this.remark = event.getRemark();
        this.updateTime = event.getUpdateTime();
    }

    @EventSourcingHandler
    public void on(PersonDeletedEvent event) {
        this.id = event.getId();
        this.deleted = true;
    }
}
