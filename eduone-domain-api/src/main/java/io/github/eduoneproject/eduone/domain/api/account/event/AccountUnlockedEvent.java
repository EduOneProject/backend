package io.github.eduoneproject.eduone.domain.api.account.event;

import lombok.Data;

import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * 账号已解锁事件
 *
 * @author summerain0
 */
@Data
public class AccountUnlockedEvent implements Serializable {
    /**
     * 账号ID
     */
    private String id;

    /**
     * 解锁时间
     */
    private OffsetDateTime unlockTime;
}
