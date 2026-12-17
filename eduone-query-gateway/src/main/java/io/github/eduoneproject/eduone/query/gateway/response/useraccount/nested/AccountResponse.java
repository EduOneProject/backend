package io.github.eduoneproject.eduone.query.gateway.response.useraccount.nested;

import lombok.Data;

import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * 账号信息
 *
 * @author summerain0
 */
@Data
public class AccountResponse implements Serializable {
    /**
     * 账号ID
     */
    private String id;

    /**
     * 注册渠道
     *
     * @see io.github.eduoneproject.eduone.domain.api.account.consts.AccountChannel
     */
    private String channel;

    /**
     * 状态
     *
     * @see io.github.eduoneproject.eduone.domain.api.account.consts.AccountStatus
     */
    private String status;

    /**
     * 账号过期时间
     */
    private OffsetDateTime expireTime;

    /**
     * 锁定时间
     */
    private OffsetDateTime lockTime;

    /**
     * 锁定原因
     */
    private String lockReason;

    /**
     * 创建时间
     */
    private OffsetDateTime createTime;

    /**
     * 更新时间
     */
    private OffsetDateTime updateTime;
}