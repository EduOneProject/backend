package io.github.eduoneproject.eduone.business.kernel.domain.person.command;

import io.github.eduoneproject.eduone.domain.api.person.consts.Gender;
import io.github.eduoneproject.eduone.domain.api.person.consts.IdCardType;
import lombok.Data;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * 更新人员命令
 *
 * @author summerain0
 */
@Data
public class UpdatePersonCommand implements Serializable {
    /**
     * 人员ID
     */
    @TargetAggregateIdentifier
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
     * 证件类型
     *
     * @see IdCardType
     */
    private String idCardType;

    /**
     * 证件号
     */
    private String idCard;

    /**
     * 性别
     *
     * @see Gender
     */
    private String gender;

    /**
     * 手机号
     */
    private String phoneNumber;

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
