package io.github.eduoneproject.eduone.query.gateway.response.useraccount.nested;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * 账号角色信息
 *
 * @author summerain0
 */
@Data
public class AccountRoleResponse implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 角色ID
     */
    private String roleId;

    /**
     * 授权人
     */
    private String grantBy;

    /**
     * 授权时间
     */
    private OffsetDateTime grantTime;

    /**
     * 授权过期时间
     */
    private OffsetDateTime expireTime;

    /**
     * 状态
     *
     * @see io.github.eduoneproject.eduone.domain.api.account.consts.AccountRoleStatus
     */
    private String status;

    /**
     * 创建时间
     */
    private OffsetDateTime createTime;

    /**
     * 更新时间
     */
    private OffsetDateTime updateTime;
}