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
 * 安全对象表
 *
 * @author summerain0
 */
@Data
@Accessors(chain = true)
@TableName("bds_security_object")
public class SecurityObjectPO implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 安全对象ID
     */
    @TableId("id")
    private String id;

    /**
     * 安全对象类型
     *
     * @see io.github.eduoneproject.eduone.business.kernel.repository.consts.SecurityObjectType
     */
    @TableField("type")
    private Integer type;

    /**
     * 是否是菜单
     */
    @TableField("is_menu")
    private Boolean isMenu;

    /**
     * 名称
     */
    @TableField("name")
    private String name;

    /**
     * 显示名称
     */
    @TableField("view_name")
    private String viewName;

    /**
     * URL内容
     */
    @TableField("url_content")
    private String urlContent;

    /**
     * 描述
     */
    @TableField("`desc`")
    private String desc;

    /**
     * 扩展信息
     */
    @TableField("ext")
    private String ext;

    /**
     * 上级安全对象
     */
    @TableField("parent_id")
    private String parentId;

    /**
     * 排序
     */
    @TableField("sort")
    private Integer sort;

    /**
     * 创建者用户ID
     */
    @TableField("create_user_id")
    private String createUserId;

    /**
     * 创建时间
     */
    @TableField("create_time")
    private OffsetDateTime createTime;
}
