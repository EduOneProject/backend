package io.github.eduoneproject.eduone.domain.api.account.event;

import lombok.Data;
import org.axonframework.eventsourcing.annotation.EventTag;

import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * 账号认证已禁用事件
 *
 * @author summerain0
 */
@Data
public class AccountAuthDisabledEvent implements Serializable {
    /**
     * 账号ID
     */
    @EventTag(key = "AccountAgg")
    private String accountId;

    /**
     * 认证ID
     */
    private String authId;

    /**
     * 禁用时间
     */
    private OffsetDateTime disableTime;
}
