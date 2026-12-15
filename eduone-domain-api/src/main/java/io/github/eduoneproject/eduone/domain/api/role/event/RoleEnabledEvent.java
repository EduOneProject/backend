package io.github.eduoneproject.eduone.domain.api.role.event;

import lombok.Data;

import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * 角色已启用事件
 *
 * @author summerain0
 */
@Data
public class RoleEnabledEvent implements Serializable {
    /**
     * 角色ID
     */
    private String id;

    /**
     * 启用时间
     */
    private OffsetDateTime enableTime;
}
