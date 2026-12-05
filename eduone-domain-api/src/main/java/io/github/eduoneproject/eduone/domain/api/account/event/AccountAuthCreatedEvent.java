package io.github.eduoneproject.eduone.domain.api.account.event;

import io.github.eduoneproject.eduone.domain.api.account.consts.AccountAuthType;
import lombok.Data;
import org.axonframework.eventsourcing.annotation.EventTag;

import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * 账号认证已创建事件
 *
 * @author summerain0
 */
@Data
public class AccountAuthCreatedEvent implements Serializable {
    /**
     * 认证ID
     */
    @EventTag(key = "AccountAuthAgg")
    private String authId;

    /**
     * 账号ID
     */
    private String accountId;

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
