package io.github.eduoneproject.eduone.business.kernel.domain.account.command;

import io.github.eduoneproject.eduone.domain.api.account.consts.AccountChannel;
import io.github.eduoneproject.eduone.domain.api.account.consts.AccountStatus;
import lombok.Data;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * 创建账号命令
 *
 * @author summerain0
 */
@Data
public class CreateAccountCommand implements Serializable {
    /**
     * 账号ID
     */
    @TargetAggregateIdentifier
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
     * 状态
     *
     * @see AccountStatus
     */
    private String status;

    /**
     * 账号过期时间
     */
    private OffsetDateTime expireTime;

    /**
     * 创建时间
     */
    private OffsetDateTime createTime;
}
