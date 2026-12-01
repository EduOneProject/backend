package io.github.eduoneproject.eduone.business.kernel.domain.user.command;

import io.github.eduoneproject.eduone.domain.api.user.consts.UserStatus;
import lombok.Data;
import org.axonframework.messaging.commandhandling.annotation.Command;
import org.axonframework.modelling.annotation.TargetEntityId;

import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * 更新用户命令
 *
 * @author summerain0
 */
@Data
@Command(routingKey = "id")
public class UpdateUserCommand implements Serializable {
    /**
     * 用户ID
     */
    @TargetEntityId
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
     * 更新时间
     */
    private OffsetDateTime updateTime;
}
