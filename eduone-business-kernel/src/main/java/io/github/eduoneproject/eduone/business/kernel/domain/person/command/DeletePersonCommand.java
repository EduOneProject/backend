package io.github.eduoneproject.eduone.business.kernel.domain.person.command;

import lombok.Data;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * 删除人员命令
 *
 * @author summerain0
 */
@Data
public class DeletePersonCommand implements Serializable {
    /**
     * 人员ID
     */
    @TargetAggregateIdentifier
    private String id;

    /**
     * 删除时间
     */
    private OffsetDateTime deleteTime;
}
