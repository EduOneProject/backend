package io.github.eduoneproject.eduone.domain.api.user.event;

import io.github.eduoneproject.eduone.domain.api.user.consts.UserAuthType;
import lombok.Data;
import org.axonframework.eventsourcing.annotation.EventTag;

import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * 用户认证已创建事件
 *
 * @author summerain0
 */
@Data
public class UserAuthCreatedEvent implements Serializable {
    /**
     * 认证ID
     */
    @EventTag(key = "UserAuthAgg")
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
