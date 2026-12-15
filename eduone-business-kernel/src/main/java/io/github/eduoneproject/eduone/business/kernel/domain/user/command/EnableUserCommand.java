package io.github.eduoneproject.eduone.business.kernel.domain.user.command;

import lombok.Data;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * 启用用户命令
 *
 * @author summerain0
 */
@Data
public class EnableUserCommand implements Serializable {
    /**
     * 用户ID
     */
    @TargetAggregateIdentifier
    private String id;

    /**
     * 启用时间
     */
    private OffsetDateTime enableTime;
}
