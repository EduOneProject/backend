package io.github.eduoneproject.eduone.business.kernel.domain.user.command;

import lombok.Data;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * 解锁用户认证命令
 *
 * @author summerain0
 */
@Data
public class UnlockUserAuthCommand implements Serializable {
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
     * 解锁时间
     */
    private OffsetDateTime unlockTime;
}
