package io.github.eduoneproject.eduone.business.kernel.domain.user.command;

import lombok.Data;
import org.axonframework.messaging.commandhandling.annotation.Command;
import org.axonframework.modelling.annotation.TargetEntityId;

import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * 启用用户认证命令
 *
 * @author summerain0
 */
@Data
@Command(routingKey = "authId")
public class EnableUserAuthCommand implements Serializable {
    /**
     * 认证ID
     */
    @TargetEntityId
    private String authId;

    /**
     * 用户ID
     */
    private String userId;

    /**
     * 启用时间
     */
    private OffsetDateTime enableTime;
}
