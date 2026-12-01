package io.github.eduoneproject.eduone.business.kernel.domain.account.command;

import io.github.eduoneproject.eduone.domain.api.account.consts.AccountAuthType;
import lombok.Data;
import org.axonframework.messaging.commandhandling.annotation.Command;
import org.axonframework.modelling.annotation.TargetEntityId;

import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * 创建账号认证命令
 *
 * @author summerain0
 */
@Data
@Command(routingKey = "accountId")
public class CreateAccountAuthCommand implements Serializable {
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
     * 认证类型
     *
     * @see AccountAuthType
     */
    private String authType;

    /**
     * 认证标识
     */
    private String authKey;

    /**
     * 认证凭据
     */
    private String authSecret;

    /**
     * 连续失败次数
     */
    private Integer failCount;

    /**
     * 最大失败次数
     */
    private Integer maxFailCount;

    /**
     * 凭据过期时间
     */
    private OffsetDateTime expireTime;

    /**
     * 创建时间
     */
    private OffsetDateTime createTime;
}
