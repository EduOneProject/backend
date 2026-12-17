package io.github.eduoneproject.eduone.query.gateway.response.useraccount.nested;

import lombok.Data;

import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * 用户信息
 *
 * @author summerain0
 */
@Data
public class UserResponse implements Serializable {
    /**
     * 用户ID
     */
    private String id;

    /**
     * 用户编号
     */
    private String userNo;

    /**
     * 用户名
     */
    private String userName;

    /**
     * 头像
     */
    private String avatar;

    /**
     * 状态
     *
     * @see io.github.eduoneproject.eduone.domain.api.user.consts.UserStatus
     */
    private String status;

    /**
     * 最后登录时间
     */
    private OffsetDateTime lastLoginTime;

    /**
     * 最后登录IP
     */
    private String lastLoginIp;

    /**
     * 创建时间
     */
    private OffsetDateTime createTime;

    /**
     * 更新时间
     */
    private OffsetDateTime updateTime;
}