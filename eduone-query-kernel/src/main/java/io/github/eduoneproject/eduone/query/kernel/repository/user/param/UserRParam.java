package io.github.eduoneproject.eduone.query.kernel.repository.user.param;

import io.github.eduoneproject.eduone.query.common.domain.param.ScopedParam;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;
import java.util.List;

/**
 * 用户查询条件
 *
 * @author summerain0
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class UserRParam extends ScopedParam {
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
