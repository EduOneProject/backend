package io.github.eduoneproject.eduone.business.kernel.repository.model;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * 安全对象授权信息
 *
 * @author summerain0
 */
@Data
public class AccessorSecurityAuthorizationModel implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 授权ID
     */
    private String id;

    /**
     * 安全对象ID
     */
    private String sotId;

    /**
     * 访问者ID
     */
    private String accessorId;

    /**
     * 访问者类型
     *
     * @see io.github.eduoneproject.eduone.business.kernel.repository.consts.SecurityObjectAccessorType
     */
    private Integer accessorType;

    /**
     * 授权人ID
     */
    private String createUserId;

    /**
     * 授权时间
     */
    private OffsetDateTime createTime;

    /**
     * 是否可用
     */
    private Boolean isAvailable;
}
