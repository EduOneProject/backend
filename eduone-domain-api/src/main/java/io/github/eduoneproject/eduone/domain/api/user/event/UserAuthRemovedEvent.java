package io.github.eduoneproject.eduone.domain.api.user.event;

import lombok.Data;

import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * 用户认证已移除事件
 *
 * @author summerain0
 */
@Data
public class UserAuthRemovedEvent implements Serializable {
    /**
     * 认证ID
     */
    private String authId;

    /**
     * 用户ID
     */
    private String userId;

    /**
     * 移除时间
     */
    private OffsetDateTime removeTime;
}
