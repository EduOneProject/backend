package io.github.eduoneproject.eduone.business.kernel.domain.user.command;

import lombok.Data;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * 删除用户命令
 *
 * @author summerain0
 */
@Data
public class DeleteUserCommand implements Serializable {
    /**
     * 用户ID
     */
    @TargetAggregateIdentifier
    private String id;

    /**
     * 删除时间
     */
    private OffsetDateTime deleteTime;
}
