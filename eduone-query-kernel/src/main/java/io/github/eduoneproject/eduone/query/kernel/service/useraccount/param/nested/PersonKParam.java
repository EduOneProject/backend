package io.github.eduoneproject.eduone.query.kernel.service.useraccount.param.nested;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

/**
 * 人员查询条件
 *
 * @author summerain0
 */
@Data
public class PersonKParam implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 人员ID列表
     */
    private List<String> personIdList;

    /**
     * 人员编号列表
     */
    private List<String> personNoList;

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
}
