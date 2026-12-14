package io.github.eduoneproject.eduone.business.kernel.domain.account.command;

import lombok.Data;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * 解锁账号命令
 *
 * @author summerain0
 */
@Data
public class UnlockAccountCommand implements Serializable {
    /**
     * 账号ID
     */
    @TargetAggregateIdentifier
    private String id;

    /**
     * 解锁时间
     */
    private OffsetDateTime unlockTime;
}
