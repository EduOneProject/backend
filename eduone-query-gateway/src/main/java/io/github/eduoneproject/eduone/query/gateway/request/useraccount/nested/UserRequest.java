package io.github.eduoneproject.eduone.query.gateway.request.useraccount.nested;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * 用户查询请求条件
 *
 * @author summerain0
 */
@Data
public class UserRequest implements Serializable {
    /**
     * 用户ID列表
     */
    private List<String> userIdList;

    /**
     * 用户编号列表
     */
    private List<String> userNoList;

    /**
     * 用户名
     */
    private String userName;

    /**
     * 状态
     *
     * @see io.github.eduoneproject.eduone.domain.api.user.consts.UserStatus
     */
    private String status;
}
