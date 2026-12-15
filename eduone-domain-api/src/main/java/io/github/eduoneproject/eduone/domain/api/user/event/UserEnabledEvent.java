package io.github.eduoneproject.eduone.domain.api.user.event;

import lombok.Data;

import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * 用户已启用事件
 *
 * @author summerain0
 */
@Data
public class UserEnabledEvent implements Serializable {
    /**
     * 用户ID
     */
    private String id;

    /**
     * 启用时间
     */
    private OffsetDateTime enableTime;
}
