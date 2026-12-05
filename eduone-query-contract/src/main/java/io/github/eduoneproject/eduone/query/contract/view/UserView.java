package io.github.eduoneproject.eduone.query.contract.view;

import io.github.eduoneproject.eduone.domain.api.user.consts.UserStatus;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * 用户信息
 *
 * @author summerain0
 */
@Data
public class UserView implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 用户ID
     */
    private String id;

    /**
     * 用户编号
     */
    private String userNo;

    /**
     * 关联人员ID
     */
    private String personId;

    /**
     * 用户类型
     */
    private String userType;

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
     * @see UserStatus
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
     * 创建人
     */
    private String createUserId;

    /**
     * 创建时间
     */
    private OffsetDateTime createTime;

    /**
     * 更新人
     */
    private String updateUserId;

    /**
     * 更新时间
     */
    private OffsetDateTime updateTime;
}
