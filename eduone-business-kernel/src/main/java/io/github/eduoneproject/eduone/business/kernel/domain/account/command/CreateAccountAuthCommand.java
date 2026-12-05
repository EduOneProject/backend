package io.github.eduoneproject.eduone.business.kernel.domain.account.command;

import io.github.eduoneproject.eduone.domain.api.account.consts.AccountAuthType;
import lombok.AccessLevel;
import lombok.Data;
import lombok.Setter;
import org.apache.commons.codec.digest.DigestUtils;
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
@Command(routingKey = "authId")
public class CreateAccountAuthCommand implements Serializable {
    /**
     * 认证ID
     */
    @TargetEntityId
    @Setter(AccessLevel.PRIVATE)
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
