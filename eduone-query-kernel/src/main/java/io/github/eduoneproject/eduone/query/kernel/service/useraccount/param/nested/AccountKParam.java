package io.github.eduoneproject.eduone.query.kernel.service.useraccount.param.nested;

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
public class AccountKParam implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 账号ID列表
     */
    private List<String> accountIdList;

    /**
     * 注册渠道列表
     */
    private List<String> channelList;

    /**
     * 状态
     */
    private String status;
}
