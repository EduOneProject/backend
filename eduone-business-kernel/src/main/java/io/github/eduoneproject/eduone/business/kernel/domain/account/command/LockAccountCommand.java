package io.github.eduoneproject.eduone.business.kernel.domain.account.command;

import lombok.Data;
import org.axonframework.messaging.commandhandling.annotation.Command;
import org.axonframework.modelling.annotation.TargetEntityId;

import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * 锁定账号命令
 *
 * @author summerain0
 */
@Data
@Command(routingKey = "id")
public class LockAccountCommand implements Serializable {
    /**
     * 账号ID
     */
    @TargetEntityId
    private String id;

    /**
     * 锁定时间
     */
    private OffsetDateTime lockTime;

    /**
     * 锁定原因
     */
    private String lockReason;
}
