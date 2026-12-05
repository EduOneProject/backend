package io.github.eduoneproject.eduone.business.kernel.domain.user.command;

import lombok.Data;
import org.axonframework.messaging.commandhandling.annotation.Command;
import org.axonframework.modelling.annotation.TargetEntityId;

import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * 冻结用户认证命令
 * <p>连续认证失败达到最大失败次数后发送，用于冻结该认证方式</p>
 *
 * @author summerain0
 */
@Data
@Command(routingKey = "authId")
public class LockUserAuthCommand implements Serializable {
    /**
     * 认证ID
     */
    @TargetEntityId
    private String authId;

    /**
     * 用户ID
     */
    private String userId;

    /**
     * 连续失败次数
     */
    private Integer failCount;

    /**
     * 锁定截止时间
     */
    private OffsetDateTime lockUntil;
}
