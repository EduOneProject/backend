package io.github.eduoneproject.eduone.domain.api.account.event;

import lombok.Data;

import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * 账号角色已授权事件
 *
 * @author summerain0
 */
@Data
public class AccountRoleGrantedEvent implements Serializable {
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
     * 授权时间
     */
    private OffsetDateTime grantTime;

    /**
     * 授权过期时间
     */
    private OffsetDateTime expireTime;
}
