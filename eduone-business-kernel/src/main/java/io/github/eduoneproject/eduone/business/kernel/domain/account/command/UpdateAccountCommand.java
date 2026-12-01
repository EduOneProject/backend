package io.github.eduoneproject.eduone.business.kernel.domain.account.command;

import io.github.eduoneproject.eduone.domain.api.account.consts.AccountChannel;
import lombok.Data;
import org.axonframework.messaging.commandhandling.annotation.Command;
import org.axonframework.modelling.annotation.TargetEntityId;

import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * 更新账号命令
 *
 * @author summerain0
 */
@Data
@Command(routingKey = "id")
public class UpdateAccountCommand implements Serializable {
    /**
     * 账号ID
     */
    @TargetEntityId
    private String id;

    /**
     * 关联用户ID
     */
    private String userId;

    /**
     * 注册渠道
     *
     * @see AccountChannel
     */
    private String channel;

    /**
     * 账号过期时间
     */
    private OffsetDateTime expireTime;

    /**
     * 更新时间
     */
    private OffsetDateTime updateTime;
}
