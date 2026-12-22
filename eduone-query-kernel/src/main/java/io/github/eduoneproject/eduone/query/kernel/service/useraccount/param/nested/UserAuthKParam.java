package io.github.eduoneproject.eduone.query.kernel.service.useraccount.param.nested;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

/**
 * 用户认证查询条件
 *
 * @author summerain0
 */
@Data
public class UserAuthKParam implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 认证类型
     */
    private String authType;

    /**
     * 认证标识列表
     */
    private List<String> authKey;

    /**
     * 认证标识类型
     */
    private String authKeyType;

    /**
     * 状态
     */
    private String status;
}
