package io.github.eduoneproject.eduone.business.kernel.domain.user.command;

import lombok.Data;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * 更新用户认证命令
 *
 * @author summerain0
 */
@Data
public class UpdateUserAuthCommand implements Serializable {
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
     * 认证凭据
     */
    private String authSecret;

    /**
     * 更新时间
     */
    private OffsetDateTime updateTime;
}
