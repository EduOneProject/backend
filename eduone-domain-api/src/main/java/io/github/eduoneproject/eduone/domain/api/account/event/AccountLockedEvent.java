package io.github.eduoneproject.eduone.domain.api.account.event;

import lombok.Data;

import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * 账号已锁定事件
 *
 * @author summerain0
 */
@Data
public class AccountLockedEvent implements Serializable {
    /**
     * 账号ID
     */
    private String id;

    /**
     * 锁定时间
     */
    private OffsetDateTime lockTime;

    /**
     * 锁定原因
     */
    private String lockReason;
}
