package io.github.eduoneproject.eduone.domain.api.user.event;

import io.github.eduoneproject.eduone.domain.api.user.consts.UserStatus;
import lombok.Data;
import org.axonframework.eventsourcing.annotation.EventTag;

import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * 用户已创建事件
 *
 * @author summerain0
 */
@Data
public class UserCreatedEvent implements Serializable {
    /**
     * 用户ID
     */
    @EventTag(key = "UserAgg")
    private String id;

    /**
     * 用户编号
     */
    private String userNo;

    /**
     * 关联人员ID
     */
    private String personId;

    /**
     * 用户名
     */
    private String userName;

    /**
     * 头像
     */
    private String avatar;

    /**
     * 状态
     *
     * @see UserStatus
     */
    private String status;

    /**
     * 创建时间
     */
    private OffsetDateTime createTime;
}
