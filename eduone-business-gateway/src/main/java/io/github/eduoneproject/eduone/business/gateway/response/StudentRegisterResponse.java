package io.github.eduoneproject.eduone.business.gateway.response;

import lombok.Data;

import java.io.Serializable;

/**
 * 学员注册结果响应体
 *
 * @author summerain0
 */
@Data
public class StudentRegisterResponse implements Serializable {
    /**
     * 人员ID
     */
    private String personId;

    /**
     * 用户ID
     */
    private String userId;

    /**
     * 账户ID
     */
    private String accountId;
}
