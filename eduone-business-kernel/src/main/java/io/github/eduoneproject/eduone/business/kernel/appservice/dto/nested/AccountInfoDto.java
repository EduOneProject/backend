package io.github.eduoneproject.eduone.business.kernel.appservice.dto.nested;

import io.github.eduoneproject.eduone.domain.api.account.consts.AccountChannel;
import io.github.eduoneproject.eduone.domain.api.account.consts.AccountStatus;
import lombok.Data;

import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * 账号信息
 *
 * @author summerain0
 */
@Data
public class AccountInfoDto implements Serializable {
    /**
     * 注册渠道
     *
     * @see AccountChannel
     */
    private String channel;

    /**
     * 状态
     *
     * @see AccountStatus
     */
    private String status;

    /**
     * 账号过期时间
     */
    private OffsetDateTime expireTime;
}
