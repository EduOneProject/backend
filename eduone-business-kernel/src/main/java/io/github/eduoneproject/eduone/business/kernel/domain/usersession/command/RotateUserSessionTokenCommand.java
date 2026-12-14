package io.github.eduoneproject.eduone.business.kernel.domain.usersession.command;

import lombok.Data;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * 轮换用户会话令牌命令
 *
 * @author summerain0
 */
@Data
public class RotateUserSessionTokenCommand implements Serializable {
    /**
     * 会话ID
     */
    @TargetAggregateIdentifier
    private String id;

    /**
     * 轮换时间
     */
    private OffsetDateTime rotateTime;
}
