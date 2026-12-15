package io.github.eduoneproject.eduone.domain.api.role.event;

import lombok.Data;

import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * 角色已停用事件
 *
 * @author summerain0
 */
@Data
public class RoleDisabledEvent implements Serializable {
    /**
     * 角色ID
     */
    private String id;

    /**
     * 停用时间
     */
    private OffsetDateTime disableTime;
}
