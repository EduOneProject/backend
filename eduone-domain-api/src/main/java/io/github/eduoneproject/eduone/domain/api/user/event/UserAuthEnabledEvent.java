package io.github.eduoneproject.eduone.domain.api.user.event;

import lombok.Data;

import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * 用户认证已启用事件
 *
 * @author summerain0
 */
@Data
public class UserAuthEnabledEvent implements Serializable {
    /**
     * 认证ID
     */
    private String authId;

    /**
     * 用户ID
     */
    private String userId;

    /**
     * 启用时间
     */
    private OffsetDateTime enableTime;
}
