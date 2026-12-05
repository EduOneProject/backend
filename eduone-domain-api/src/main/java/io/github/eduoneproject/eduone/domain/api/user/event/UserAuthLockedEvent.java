package io.github.eduoneproject.eduone.domain.api.user.event;

import lombok.Data;
import org.axonframework.eventsourcing.annotation.EventTag;

import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * 用户认证已冻结事件
 *
 * @author summerain0
 */
@Data
public class UserAuthLockedEvent implements Serializable {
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
     * 连续失败次数
     */
    private Integer failCount;

    /**
     * 锁定截止时间
     */
    private OffsetDateTime lockUntil;
}
