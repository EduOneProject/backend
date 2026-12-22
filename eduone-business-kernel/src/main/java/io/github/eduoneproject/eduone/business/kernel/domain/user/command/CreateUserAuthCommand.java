package io.github.eduoneproject.eduone.business.kernel.domain.user.command;

import io.github.eduoneproject.eduone.domain.api.user.consts.UserAuthKeyType;
import io.github.eduoneproject.eduone.domain.api.user.consts.UserAuthType;
import lombok.AccessLevel;
import lombok.Data;
import lombok.Setter;
import org.apache.commons.codec.digest.DigestUtils;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * 创建用户认证命令
 *
 * @author summerain0
 */
@Data
public class CreateUserAuthCommand implements Serializable {
    /**
     * 认证ID
     */
    @TargetAggregateIdentifier
    @Setter(AccessLevel.PRIVATE)
    private String authId;

    /**
     * 用户ID
     */
    private String userId;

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

    /**
     * 创建时间
     */
    private OffsetDateTime createTime;

    /**
     * 获取认证ID
     *
     * @return 认证ID
     */
    public String getAuthId() {
        if (this.authId == null) {
            this.setAuthId(DigestUtils.md5Hex(this.authKey));
        }
        return this.authId;
    }
}
