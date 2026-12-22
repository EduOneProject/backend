package io.github.eduoneproject.eduone.business.kernel.appservice.dto.nested;

import lombok.Data;

import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * 账号角色信息
 *
 * @author summerain0
 */
@Data
public class AccountRoleInfoDto implements Serializable {
    /**
     * 角色ID
     */
    private String roleId;

    /**
     * 授权过期时间
     */
    private OffsetDateTime expireTime;
}
