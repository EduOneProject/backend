package io.github.eduoneproject.eduone.query.gateway.response.useraccount.nested;

import lombok.Data;

import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * 用户认证信息
 *
 * @author summerain0
 */
@Data
public class UserAuthResponse implements Serializable {
    /**
     * 认证类型
     *
     * @see io.github.eduoneproject.eduone.domain.api.user.consts.UserAuthType
     */
    private String authType;

    /**
     * 认证标识
     */
    private String authKey;

    /**
     * 认证标识类型
     *
     * @see io.github.eduoneproject.eduone.domain.api.user.consts.UserAuthKeyType
     */
    private String authKeyType;

    /**
     * 最后认证时间
     */
    private OffsetDateTime lastAuthTime;

    /**
     * 最后认证IP
     */
    private String lastAuthIp;

    /**
     * 状态
     *
     * @see io.github.eduoneproject.eduone.domain.api.user.consts.UserAuthStatus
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
