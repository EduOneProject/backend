package io.github.eduoneproject.eduone.domain.api.account.event;

import lombok.Data;
import org.axonframework.eventsourcing.annotation.EventTag;

import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * 账号认证已冻结事件
 *
 * @author summerain0
 */
@Data
public class AccountAuthLockedEvent implements Serializable {
    /**
     * 认证ID
     */
    @EventTag(key = "AccountAuthAgg")
    private String authId;

    /**
     * 账号ID
     */
    private String accountId;

    /**
     * 连续失败次数
     */
    private Integer failCount;

    /**
     * 锁定截止时间
     */
    private OffsetDateTime lockUntil;
}
