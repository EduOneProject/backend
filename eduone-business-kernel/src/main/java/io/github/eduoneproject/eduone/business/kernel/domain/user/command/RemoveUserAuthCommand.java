package io.github.eduoneproject.eduone.business.kernel.domain.user.command;

import lombok.Data;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * 移除用户认证命令
 *
 * @author summerain0
 */
@Data
public class RemoveUserAuthCommand implements Serializable {
    /**
     * 认证ID
     */
    @TargetAggregateIdentifier
    private String authId;

    /**
     * 用户ID
     */
    private String userId;

    /**
     * 移除时间
     */
    private OffsetDateTime removeTime;
}
