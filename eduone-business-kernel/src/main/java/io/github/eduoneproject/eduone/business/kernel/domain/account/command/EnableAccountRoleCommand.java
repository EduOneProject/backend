package io.github.eduoneproject.eduone.business.kernel.domain.account.command;

import lombok.Data;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * 启用账号角色命令
 *
 * @author summerain0
 */
@Data
public class EnableAccountRoleCommand implements Serializable {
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
     * 启用时间
     */
    private OffsetDateTime enableTime;
}
