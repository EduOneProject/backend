package io.github.eduoneproject.eduone.business.kernel.domain.user.command;

import lombok.Data;
import org.axonframework.messaging.commandhandling.annotation.Command;
import org.axonframework.modelling.annotation.TargetEntityId;

import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * 删除用户命令
 *
 * @author summerain0
 */
@Data
@Command(routingKey = "id")
public class DeleteUserCommand implements Serializable {
    /**
     * 用户ID
     */
    @TargetEntityId
    private String id;

    /**
     * 删除时间
     */
    private OffsetDateTime deleteTime;
}
