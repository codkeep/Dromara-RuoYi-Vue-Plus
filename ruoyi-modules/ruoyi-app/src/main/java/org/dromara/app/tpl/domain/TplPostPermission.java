package org.dromara.app.tpl.domain;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.Version;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;

/**
 * 模板岗位权限对象 tpl_post_permission
 *
 * @author Lion Li
 * @date 2026-04-14
 */
@Data
@TableName("tpl_post_permission")
public class TplPostPermission implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 岗位id
     */
    private Long postId;

    /**
     * 权限id
     */
    private Long permissionId;

    /**
     * 权限类型 对应org.dromara.app.pj.domain.PjPermission-->type
     */
    private Long type;

    /**
     * 状态 1:正常 0:删除
     */
    private Long state;

    /**
     * 版本号
     */
    @Version
    private Long version;

    /**
     * 创建用户ID
     */
    @TableField(value = "create_user", fill = FieldFill.INSERT)
    private Long createUser;

    /**
     * 创建时间
     */
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private Date createTime;

    /**
     * 最近更新用户ID
     */
    @TableField(value = "update_user", fill = FieldFill.INSERT_UPDATE)
    private Long updateUser;

    /**
     * 最近更新时间
     */
    @TableField(value = "update_time", fill = FieldFill.INSERT_UPDATE)
    private Date updateTime;


}
