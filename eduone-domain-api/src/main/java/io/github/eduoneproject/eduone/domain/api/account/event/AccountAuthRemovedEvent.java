package io.github.eduoneproject.eduone.domain.api.account.event;

import lombok.Data;
import org.axonframework.eventsourcing.annotation.EventTag;

import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * 账号认证已移除事件
 *
 * @author summerain0
 */
@Data
public class AccountAuthRemovedEvent implements Serializable {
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
     * 移除时间
     */
    private OffsetDateTime removeTime;
}
