package io.github.eduoneproject.eduone.business.kernel.domain.person.agg;

import io.github.eduoneproject.eduone.business.kernel.domain.person.command.CreatePersonCommand;
import io.github.eduoneproject.eduone.business.kernel.domain.person.command.DeletePersonCommand;
import io.github.eduoneproject.eduone.business.kernel.domain.person.command.UpdatePersonCommand;
import io.github.eduoneproject.eduone.domain.api.person.event.PersonCreatedEvent;
import io.github.eduoneproject.eduone.domain.api.person.event.PersonDeletedEvent;
import io.github.eduoneproject.eduone.domain.api.person.event.PersonUpdatedEvent;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.eventsourcing.annotation.EventSourcingHandler;
import org.axonframework.eventsourcing.annotation.reflection.EntityCreator;
import org.axonframework.extension.spring.stereotype.EventSourced;
import org.axonframework.messaging.commandhandling.annotation.CommandHandler;
import org.axonframework.messaging.eventhandling.gateway.EventAppender;

import java.time.OffsetDateTime;

/**
 * 人员聚合根
 *
 * @author summerain0
 */
@Slf4j
@EventSourced(tagKey = "PersonAgg")
public class PersonAgg {
    /**
     * 人员ID
     */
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
     * 性别
     *
     * @see io.github.eduoneproject.eduone.domain.api.person.consts.Gender
     */
    private String gender;

    /**
     * 手机号
     */
    private String mobile;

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

    @EntityCreator
    public PersonAgg() {
    }

    @CommandHandler
    public static void handle(CreatePersonCommand command, EventAppender eventAppender) {
        PersonCreatedEvent event = new PersonCreatedEvent();
        event.setId(command.getId());
        event.setPersonNo(command.getPersonNo());
        event.setRealName(command.getRealName());
        event.setNickName(command.getNickName());
        event.setGender(command.getGender());
        event.setMobile(command.getMobile());
        event.setEmail(command.getEmail());
        event.setRemark(command.getRemark());
        event.setCreateTime(command.getCreateTime());
        eventAppender.append(event);
    }

    @CommandHandler
    public static void handle(UpdatePersonCommand command, EventAppender eventAppender) {
        PersonUpdatedEvent event = new PersonUpdatedEvent();
        event.setId(command.getId());
        event.setPersonNo(command.getPersonNo());
        event.setRealName(command.getRealName());
        event.setNickName(command.getNickName());
        event.setGender(command.getGender());
        event.setMobile(command.getMobile());
        event.setEmail(command.getEmail());
        event.setRemark(command.getRemark());
        event.setUpdateTime(command.getUpdateTime());
        eventAppender.append(event);
    }

    @CommandHandler
    public static void handle(DeletePersonCommand command, EventAppender eventAppender) {
        PersonDeletedEvent event = new PersonDeletedEvent();
        event.setId(command.getId());
        event.setDeleteTime(command.getDeleteTime());
        eventAppender.append(event);
    }

    @EventSourcingHandler
    public void on(PersonCreatedEvent event) {
        this.id = event.getId();
        this.personNo = event.getPersonNo();
        this.realName = event.getRealName();
        this.nickName = event.getNickName();
        this.gender = event.getGender();
        this.mobile = event.getMobile();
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
        this.gender = event.getGender();
        this.mobile = event.getMobile();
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
