package io.github.eduoneproject.eduone.business.kernel.domain.account.command;

import lombok.Data;
import org.axonframework.messaging.commandhandling.annotation.Command;
import org.axonframework.modelling.annotation.TargetEntityId;

import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * 禁用账号命令
 *
 * @author summerain0
 */
@Data
@Command(routingKey = "id")
public class DisableAccountCommand implements Serializable {
    /**
     * 账号ID
     */
    @TargetEntityId
    private String id;

    /**
     * 禁用时间
     */
    private OffsetDateTime disableTime;
}
