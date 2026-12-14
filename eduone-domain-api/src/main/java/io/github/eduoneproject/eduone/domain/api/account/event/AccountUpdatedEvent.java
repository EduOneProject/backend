package io.github.eduoneproject.eduone.domain.api.account.event;

import io.github.eduoneproject.eduone.domain.api.account.consts.AccountChannel;
import lombok.Data;

import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * 账号已更新事件
 *
 * @author summerain0
 */
@Data
public class AccountUpdatedEvent implements Serializable {
    /**
     * 账号ID
     */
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
