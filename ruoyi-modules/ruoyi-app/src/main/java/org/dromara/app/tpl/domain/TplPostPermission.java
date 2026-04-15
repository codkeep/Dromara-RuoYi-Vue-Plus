package org.dromara.app.tpl.domain;

import org.dromara.common.mybatis.core.domain.BaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 模板岗位权限对象 tpl_post_permission
 *
 * @author Lion Li
 * @date 2026-04-14
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("tpl_post_permission")
public class TplPostPermission extends BaseEntity {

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
    private Long createUser;

    /**
     * 最近更新用户ID
     */
    private Long updateUser;


}
