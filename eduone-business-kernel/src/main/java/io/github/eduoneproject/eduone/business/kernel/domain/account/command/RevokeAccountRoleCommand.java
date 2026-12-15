package io.github.eduoneproject.eduone.business.kernel.domain.account.command;

import lombok.Data;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * 取消授权账号角色命令
 *
 * @author summerain0
 */
@Data
public class RevokeAccountRoleCommand implements Serializable {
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
     * 取消授权时间
     */
    private OffsetDateTime revokeTime;
}
