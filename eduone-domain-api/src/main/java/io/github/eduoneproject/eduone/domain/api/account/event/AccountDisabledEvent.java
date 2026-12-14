package io.github.eduoneproject.eduone.domain.api.account.event;

import lombok.Data;

import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * 账号已禁用事件
 *
 * @author summerain0
 */
@Data
public class AccountDisabledEvent implements Serializable {
    /**
     * 账号ID
     */
    private String id;

    /**
     * 禁用时间
     */
    private OffsetDateTime disableTime;
}
