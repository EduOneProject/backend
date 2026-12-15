package io.github.eduoneproject.eduone.business.kernel.appservice.dto.nested;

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
}
