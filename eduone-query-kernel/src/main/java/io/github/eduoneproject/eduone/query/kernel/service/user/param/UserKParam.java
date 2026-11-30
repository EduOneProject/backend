package io.github.eduoneproject.eduone.query.kernel.service.user.param;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

/**
 * 用户查询条件
 *
 * @author summerain0
 */
@Data
public class UserKParam implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 用户ID集合
     */
    private List<String> idList;

    /**
     * 关联人员ID
     */
    private String personId;

    /**
     * 用户编号
     */
    private String userNo;

    /**
     * 用户名
     */
    private String userName;

    /**
     * 用户类型
     */
    private String userType;

    /**
     * 状态
     */
    private String status;
}
