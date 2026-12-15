package io.github.eduoneproject.eduone.domain.api.account.event;

import lombok.Data;

import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * 账号角色已启用事件
 *
 * @author summerain0
 */
@Data
public class AccountRoleEnabledEvent implements Serializable {
    /**
     * 账号角色ID
     */
    private String id;

    /**
     * 账号ID
     */
    private String accountId;

    /**
     * 角色ID
     */
    private String roleId;

    /**
     * 启用时间
     */
    private OffsetDateTime enableTime;
}
