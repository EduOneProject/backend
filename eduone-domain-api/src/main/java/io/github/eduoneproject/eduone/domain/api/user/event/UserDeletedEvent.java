package io.github.eduoneproject.eduone.domain.api.user.event;

import lombok.Data;

import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * 用户已删除事件
 *
 * @author summerain0
 */
@Data
public class UserDeletedEvent implements Serializable {
    /**
     * 用户ID
     */
    private String id;

    /**
     * 删除时间
     */
    private OffsetDateTime deleteTime;
}
