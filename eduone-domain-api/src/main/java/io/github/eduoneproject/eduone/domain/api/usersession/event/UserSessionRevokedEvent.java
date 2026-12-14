package io.github.eduoneproject.eduone.domain.api.usersession.event;

import lombok.Data;

import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * 用户会话已销毁事件
 *
 * @author summerain0
 */
@Data
public class UserSessionRevokedEvent implements Serializable {
    /**
     * 会话ID
     */
    private String id;

    /**
     * 销毁时间
     */
    private OffsetDateTime revokeTime;
}
