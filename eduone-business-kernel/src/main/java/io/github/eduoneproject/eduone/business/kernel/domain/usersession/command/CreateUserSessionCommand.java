package io.github.eduoneproject.eduone.business.kernel.domain.usersession.command;

import lombok.Data;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * 创建用户会话命令
 *
 * @author summerain0
 */
@Data
public class CreateUserSessionCommand implements Serializable {
    /**
     * 会话ID
     */
    @TargetAggregateIdentifier
    private String id;

    /**
     * 用户ID
     */
    private String userId;

    /**
     * 激活时间
     */
    private OffsetDateTime activeTime;
}
