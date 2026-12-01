package io.github.eduoneproject.eduone.domain.api.person.event;

import lombok.Data;
import org.axonframework.eventsourcing.annotation.EventTag;

import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * 人员已删除事件
 *
 * @author summerain0
 */
@Data
public class PersonDeletedEvent implements Serializable {
    /**
     * 人员ID
     */
    @EventTag(key = "PersonAgg")
    private String id;

    /**
     * 删除时间
     */
    private OffsetDateTime deleteTime;
}
