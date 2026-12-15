package io.github.eduoneproject.eduone.domain.api.user.event;

import lombok.Data;

import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * 用户已禁用事件
 *
 * @author summerain0
 */
@Data
public class UserDisabledEvent implements Serializable {
    /**
     * 用户ID
     */
    private String id;

    /**
     * 禁用时间
     */
    private OffsetDateTime disableTime;
}
