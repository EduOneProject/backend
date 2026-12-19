package io.github.eduoneproject.eduone.business.kernel.repository.pojo;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * 安全对象授权信息
 *
 * @author summerain0
 */
@Data
@Accessors(chain = true)
@TableName("bds_accessor_security_authorization")
public class AccessorSecurityAuthorizationPO implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 授权ID
     */
    @TableId("id")
    private String id;

    /**
     * 安全对象ID
     */
    @TableField("sot_id")
    private String sotId;

    /**
     * 访问者ID
     */
    @TableField("accessor_id")
    private String accessorId;

    /**
     * 访问者类型
     *
     * @see io.github.eduoneproject.eduone.business.kernel.repository.consts.SecurityObjectAccessorType
     */
    @TableField("accessor_type")
    private Integer accessorType;

    /**
     * 授权人ID
     */
    @TableField("create_user_id")
    private String createUserId;

    /**
     * 授权时间
     */
    @TableField("create_time")
    private OffsetDateTime createTime;

    /**
     * 是否可用
     */
    @TableField("is_available")
    private Boolean isAvailable;
}
