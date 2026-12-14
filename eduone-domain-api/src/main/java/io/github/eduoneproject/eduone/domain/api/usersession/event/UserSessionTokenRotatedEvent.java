package io.github.eduoneproject.eduone.domain.api.usersession.event;

import lombok.Data;

import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * 用户会话令牌已轮换事件
 *
 * @author summerain0
 */
@Data
public class UserSessionTokenRotatedEvent implements Serializable {
    /**
     * 会话ID
     */
    private String id;

    /**
     * 用户ID
     */
    private String userId;

    /**
     * 轮换时间
     */
    private OffsetDateTime rotateTime;
}
