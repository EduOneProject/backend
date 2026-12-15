package io.github.eduoneproject.eduone.domain.api.role.event;

import lombok.Data;

import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * 角色已删除事件
 *
 * @author summerain0
 */
@Data
public class RoleDeletedEvent implements Serializable {
    /**
     * 角色ID
     */
    private String id;

    /**
     * 删除时间
     */
    private OffsetDateTime deleteTime;
}
