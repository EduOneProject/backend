package io.github.eduoneproject.eduone.query.gateway.request.useraccount.nested;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * 账号查询请求条件
 *
 * @author summerain0
 */
@Data
public class AccountRequest implements Serializable {
    /**
     * 账号ID列表
     */
    private List<String> accountIdList;

    /**
     * 注册渠道列表
     *
     * @see io.github.eduoneproject.eduone.domain.api.account.consts.AccountChannel
     */
    private List<String> channelList;

    /**
     * 状态
     *
     * @see io.github.eduoneproject.eduone.domain.api.account.consts.AccountStatus
     */
    private String status;
}
