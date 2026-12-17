package io.github.eduoneproject.eduone.query.kernel.repository.useraccount.dto;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * 账号角色信息dto
 *
 * @author summerain0
 */
@Data
public class AccountRoleDto implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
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
