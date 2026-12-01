package io.github.eduoneproject.eduone.business.kernel.domain.person.command;

import lombok.Data;
import org.axonframework.eventsourcing.annotation.EventTag;
import org.axonframework.messaging.commandhandling.annotation.Command;
import org.axonframework.modelling.annotation.TargetEntityId;

import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * 删除人员命令
 *
 * @author summerain0
 */
@Data
@Command(routingKey = "id")
public class DeletePersonCommand implements Serializable {
    /**
     * 人员ID
     */
    @TargetEntityId
    private String id;

    /**
     * 删除时间
     */
    private OffsetDateTime deleteTime;
}
