package io.github.eduoneproject.eduone.business.kernel.domain.account.command;

import lombok.Data;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * 授权账号角色命令
 *
 * @author summerain0
 */
@Data
public class GrantAccountRoleCommand implements Serializable {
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
     * 授权时间
     */
    private OffsetDateTime grantTime;

    /**
     * 授权过期时间
     */
    private OffsetDateTime expireTime;
}
