package io.github.eduoneproject.eduone.business.kernel.appservice.dto;

import lombok.Data;

import java.io.Serializable;

/**
 * 申请用户账号结果
 *
 * @author summerain0
 */
@Data
public class ApplyUserAccountResultDto implements Serializable {
    /**
     * 人员ID
     */
    private String personId;

    /**
     * 用户ID
     */
    private String userId;

    /**
     * 账号ID
     */
    private String accountId;
}
