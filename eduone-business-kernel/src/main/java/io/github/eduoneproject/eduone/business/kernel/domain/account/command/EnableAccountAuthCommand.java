package io.github.eduoneproject.eduone.business.kernel.domain.account.command;

import lombok.Data;
import org.axonframework.messaging.commandhandling.annotation.Command;
import org.axonframework.modelling.annotation.TargetEntityId;

import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * 启用账号认证命令
 *
 * @author summerain0
 */
@Data
@Command(routingKey = "accountId")
public class EnableAccountAuthCommand implements Serializable {
    /**
     * 账号ID
     */
    @TargetEntityId
    private String accountId;

    /**
     * 认证ID
     */
    private String authId;

    /**
     * 启用时间
     */
    private OffsetDateTime enableTime;
}
