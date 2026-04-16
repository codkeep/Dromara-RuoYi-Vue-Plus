package org.dromara.app.tpl.domain.bo;

import org.dromara.app.tpl.domain.TplPostPermission;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 模板岗位权限业务对象 tpl_post_permission
 *
 * @author Lion Li
 * @date 2026-04-14
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = TplPostPermission.class, reverseConvertGenerate = false)
public class TplPostPermissionBo extends BaseEntity {

    /**
     * 主键ID
     */
    @NotNull(message = "主键ID不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 岗位id
     */
    @NotNull(message = "岗位id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long postId;

    /**
     * 权限id
     */
    @NotNull(message = "权限id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long permissionId;

    @NotNull(message = "权限分类id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long type;

    /**
     * 状态 1:正常 0:删除
     */
    @NotNull(message = "状态 1:正常 0:删除不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long state;

    /**
     * 创建用户ID
     */
    private Long createUser;

    /**
     * 最近更新用户ID
     */
    private Long updateUser;


}
