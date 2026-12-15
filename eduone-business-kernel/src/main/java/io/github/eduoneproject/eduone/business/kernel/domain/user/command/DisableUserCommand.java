package io.github.eduoneproject.eduone.business.kernel.domain.user.command;

import lombok.Data;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * 禁用用户命令
 *
 * @author summerain0
 */
@Data
public class DisableUserCommand implements Serializable {
    /**
     * 用户ID
     */
    @TargetAggregateIdentifier
    private String id;

    /**
     * 禁用时间
     */
    private OffsetDateTime disableTime;
}
