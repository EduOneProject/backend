package io.github.eduoneproject.eduone.business.kernel.repository.model;

import io.github.eduoneproject.eduone.business.kernel.repository.dto.SecurityObjectExt;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * 安全对象信息
 *
 * @author summerain0
 */
@Data
public class SecurityObjectModel implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 安全对象ID
     */
    private String id;

    /**
     * 安全对象类型
     *
     * @see io.github.eduoneproject.eduone.business.kernel.repository.consts.SecurityObjectType
     */
    private Integer type;

    /**
     * 是否是菜单
     */
    private Boolean isMenu;

    /**
     * 名称
     */
    private String name;

    /**
     * 显示名称
     */
    private String viewName;

    /**
     * URL内容
     */
    private String urlContent;

    /**
     * 描述
     */
    private String desc;

    /**
     * 扩展信息
     */
    private SecurityObjectExt ext;

    /**
     * 上级安全对象
     */
    private String parentId;

    /**
     * 排序
     */
    private Integer sort;

    /**
     * 创建者用户ID
     */
    private String createUserId;

    /**
     * 创建时间
     */
    private OffsetDateTime createTime;
}
