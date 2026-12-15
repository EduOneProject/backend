package io.github.eduoneproject.eduone.business.kernel.domain.role.command;

import lombok.Data;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * 停用角色命令
 *
 * @author summerain0
 */
@Data
public class DisableRoleCommand implements Serializable {
    /**
     * 角色ID
     */
    @TargetAggregateIdentifier
    private String id;

    /**
     * 停用时间
     */
    private OffsetDateTime disableTime;
}
