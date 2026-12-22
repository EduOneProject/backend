package io.github.eduoneproject.eduone.query.gateway.request.useraccount.nested;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * 用户认证查询请求条件
 *
 * @author summerain0
 */
@Data
public class UserAuthRequest implements Serializable {
    /**
     * 认证类型
     *
     * @see io.github.eduoneproject.eduone.domain.api.user.consts.UserAuthType
     */
    private String authType;

    /**
     * 认证标识
     */
    private List<String> authKey;

    /**
     * 认证标识类型
     *
     * @see io.github.eduoneproject.eduone.domain.api.user.consts.UserAuthKeyType
     */
    private String authKeyType;

    /**
     * 状态
     *
     * @see io.github.eduoneproject.eduone.domain.api.user.consts.UserAuthStatus
     */
    private String status;
}
