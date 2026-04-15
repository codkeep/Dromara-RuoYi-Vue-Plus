package org.dromara.app.pj.domain.bo;

import org.dromara.app.pj.domain.PjPostPermission;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 模板岗位权限业务对象 pj_post_permission
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = PjPostPermission.class, reverseConvertGenerate = false)
public class PjPostPermissionBo extends BaseEntity {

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

    /**
     * 备注
     */
    private String remark;


}
