package io.github.eduoneproject.eduone.domain.api.user.event;

import lombok.Data;
import org.axonframework.eventsourcing.annotation.EventTag;

import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * 用户认证已禁用事件
 *
 * @author summerain0
 */
@Data
public class UserAuthDisabledEvent implements Serializable {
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
     * 禁用时间
     */
    private OffsetDateTime disableTime;
}
