package io.github.eduoneproject.eduone.business.kernel.domain.user.command;

import lombok.Data;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * 启用用户认证命令
 *
 * @author summerain0
 */
@Data
public class EnableUserAuthCommand implements Serializable {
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
     * 启用时间
     */
    private OffsetDateTime enableTime;
}
