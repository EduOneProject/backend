package io.github.eduoneproject.eduone.business.kernel.domain.account.command;

import lombok.Data;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * 停用账号角色命令
 *
 * @author summerain0
 */
@Data
public class DisableAccountRoleCommand implements Serializable {
    /**
     * 账号ID
     */
    @TargetAggregateIdentifier
    private String id;

    /**
     * 角色ID
     */
    private String roleId;

    /**
     * 停用时间
     */
    private OffsetDateTime disableTime;
}
