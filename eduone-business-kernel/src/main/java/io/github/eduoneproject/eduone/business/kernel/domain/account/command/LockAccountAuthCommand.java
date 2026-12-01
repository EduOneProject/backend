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
@Command(routingKey = "accountId")
public class LockAccountAuthCommand implements Serializable {
    /**
     * 账号ID
     */
    @TargetEntityId
    private String accountId;

    /**
     * 认证ID
     */
    private String authId;

    /**
     * 连续失败次数
     */
    private Integer failCount;

    /**
     * 锁定截止时间
     */
    private OffsetDateTime lockUntil;
}
