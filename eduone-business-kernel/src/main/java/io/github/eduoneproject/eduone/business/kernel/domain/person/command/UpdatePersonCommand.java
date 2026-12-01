package io.github.eduoneproject.eduone.business.kernel.domain.person.command;

import io.github.eduoneproject.eduone.domain.api.person.consts.Gender;
import lombok.Data;
import org.axonframework.messaging.commandhandling.annotation.Command;
import org.axonframework.modelling.annotation.TargetEntityId;

import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * 更新人员命令
 *
 * @author summerain0
 */
@Data
@Command(routingKey = "id")
public class UpdatePersonCommand implements Serializable {
    /**
     * 人员ID
     */
    @TargetEntityId
    private String id;

    /**
     * 人员编号
     */
    private String personNo;

    /**
     * 真实姓名
     */
    private String realName;

    /**
     * 昵称
     */
    private String nickName;

    /**
     * 性别
     *
     * @see Gender
     */
    private String gender;

    /**
     * 手机号
     */
    private String mobile;

    /**
     * 邮箱
     */
    private String email;

    /**
     * 备注
     */
    private String remark;

    /**
     * 更新时间
     */
    private OffsetDateTime updateTime;
}
