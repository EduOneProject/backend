package io.github.eduoneproject.eduone.query.kernel.repository.useraccount.param;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

/**
 * 账号查询条件
 *
 * @author summerain0
 */
@Data
public class AccountRParam implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 账号ID列表
     */
    private List<String> accountIdList;

    /**
     * 关联用户ID列表
     */
    private List<String> userIdList;

    /**
     * 注册渠道列表
     */
    private List<String> channelList;

    /**
     * 状态
     */
    private String status;
}
