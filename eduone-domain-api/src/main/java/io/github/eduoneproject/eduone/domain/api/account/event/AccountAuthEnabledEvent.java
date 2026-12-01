package io.github.eduoneproject.eduone.domain.api.account.event;

import lombok.Data;
import org.axonframework.eventsourcing.annotation.EventTag;

import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * 账号认证已启用事件
 *
 * @author summerain0
 */
@Data
public class AccountAuthEnabledEvent implements Serializable {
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
     * 启用时间
     */
    private OffsetDateTime enableTime;
}
