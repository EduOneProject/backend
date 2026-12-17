package io.github.eduoneproject.eduone.query.gateway.request.useraccount.nested;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * 人员查询请求条件
 *
 * @author summerain0
 */
@Data
public class PersonRequest implements Serializable {
    /**
     * 人员ID列表
     */
    private List<String> personIdList;

    /**
     * 人员编号列表
     */
    private List<String> personNoList;

    /**
     * 姓名
     */
    private String realName;

    /**
     * 昵称
     */
    private String nickName;

    /**
     * 性别
     *
     * @see io.github.eduoneproject.eduone.domain.api.person.consts.Gender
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
