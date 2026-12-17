package io.github.eduoneproject.eduone.query.kernel.service.useraccount.param.nested;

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
     */
    private String status;
}
