package io.github.eduoneproject.eduone.business.kernel.domain.usersession.command;

import lombok.Data;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * 销毁用户会话命令
 *
 * @author summerain0
 */
@Data
public class RevokeUserSessionCommand implements Serializable {
    /**
     * 会话ID
     */
    @TargetAggregateIdentifier
    private String id;

    /**
     * 销毁时间
     */
    private OffsetDateTime revokeTime;
}
