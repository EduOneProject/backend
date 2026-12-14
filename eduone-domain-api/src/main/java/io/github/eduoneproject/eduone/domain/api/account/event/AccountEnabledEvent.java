package io.github.eduoneproject.eduone.domain.api.account.event;

import lombok.Data;

import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * 账号已启用事件
 *
 * @author summerain0
 */
@Data
public class AccountEnabledEvent implements Serializable {
    /**
     * 账号ID
     */
    private String id;

    /**
     * 启用时间
     */
    private OffsetDateTime enableTime;
}
