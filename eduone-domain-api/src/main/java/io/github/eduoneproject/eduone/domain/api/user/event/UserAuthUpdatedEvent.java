package io.github.eduoneproject.eduone.domain.api.user.event;

import lombok.Data;

import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * 用户认证已更新事件
 *
 * @author summerain0
 */
@Data
public class UserAuthUpdatedEvent implements Serializable {
    /**
     * 认证ID
     */
    private String authId;

    /**
     * 用户ID
     */
    private String userId;

    /**
     * 认证凭据
     */
    private String authSecret;

    /**
     * 更新时间
     */
    private OffsetDateTime updateTime;
}
