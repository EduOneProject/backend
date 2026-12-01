package io.github.eduoneproject.eduone.business.kernel.domain.account.dto;

import lombok.Data;

import java.time.OffsetDateTime;

/**
 * 账号认证实体
 * <p>作为账户聚合根的子实体，由账户聚合根统一维护</p>
 *
 * @author summerain0
 */
@Data
public class AccountAuthDto {
    /**
     * 认证ID
     */
    private String authId;

    /**
     * 认证类型
     *
     * @see io.github.eduoneproject.eduone.domain.api.account.consts.AccountAuthType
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
     * 锁定截止时间
     */
    private OffsetDateTime lockUntil;

    /**
     * 状态
     *
     * @see io.github.eduoneproject.eduone.domain.api.account.consts.AccountAuthStatus
     */
    private String status;

    /**
     * 凭据过期时间
     */
    private OffsetDateTime expireTime;

    /**
     * 创建时间
     */
    private OffsetDateTime createTime;

    /**
     * 更新时间
     */
    private OffsetDateTime updateTime;
}
