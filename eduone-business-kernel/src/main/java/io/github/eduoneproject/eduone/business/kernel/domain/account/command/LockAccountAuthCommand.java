package io.github.eduoneproject.eduone.business.kernel.domain.account.command;

import lombok.Data;
import org.axonframework.messaging.commandhandling.annotation.Command;
import org.axonframework.modelling.annotation.TargetEntityId;

import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * 冻结账号认证命令
 * <p>连续认证失败达到最大失败次数后发送，用于冻结该认证方式</p>
 *
 * @author summerain0
 */
@Data
@Command(routingKey = "authId")
public class LockAccountAuthCommand implements Serializable {
    /**
     * 认证ID
     */
    @TargetEntityId
    private String authId;

    /**
     * 账号ID
     */
    private String accountId;

    /**
     * 连续失败次数
     */
    private Integer failCount;

    /**
     * 锁定截止时间
     */
    private OffsetDateTime lockUntil;
}
