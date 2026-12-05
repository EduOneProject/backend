package io.github.eduoneproject.eduone.business.kernel.domain.account.command;

import lombok.Data;
import org.axonframework.messaging.commandhandling.annotation.Command;
import org.axonframework.modelling.annotation.TargetEntityId;

import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * 解锁账号认证命令
 *
 * @author summerain0
 */
@Data
@Command(routingKey = "authId")
public class UnlockAccountAuthCommand implements Serializable {
    /**
     * 认证ID
     */
    @TargetEntityId
    private String authId;

    /**
     * 账号ID
     */
    private String accountId;

    /**
     * 解锁时间
     */
    private OffsetDateTime unlockTime;
}
