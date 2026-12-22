package io.github.eduoneproject.eduone.business.kernel.appservice.dto.nested;

import io.github.eduoneproject.eduone.domain.api.user.consts.UserAuthKeyType;
import io.github.eduoneproject.eduone.domain.api.user.consts.UserAuthType;
import lombok.Data;

import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * 用户认证信息
 *
 * @author summerain0
 */
@Data
public class UserAuthInfoDto implements Serializable {
    /**
     * 认证类型
     *
     * @see UserAuthType
     */
    private String authType;

    /**
     * 认证标识
     */
    private String authKey;

    /**
     * 认证标识类型
     *
     * @see UserAuthKeyType
     */
    private String authKeyType;

    /**
     * 认证凭据
     */
    private String authSecret;

    /**
     * 凭据过期时间
     */
    private OffsetDateTime expireTime;
}
