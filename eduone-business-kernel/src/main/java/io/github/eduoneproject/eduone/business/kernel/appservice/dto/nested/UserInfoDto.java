package io.github.eduoneproject.eduone.business.kernel.appservice.dto.nested;

import io.github.eduoneproject.eduone.domain.api.user.consts.UserStatus;
import lombok.Data;

import java.io.Serializable;

/**
 * 用户信息
 *
 * @author summerain0
 */
@Data
public class UserInfoDto implements Serializable {
    /**
     * 用户编号
     */
    private String userNo;

    /**
     * 关联人员ID
     */
    private String personId;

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
}
