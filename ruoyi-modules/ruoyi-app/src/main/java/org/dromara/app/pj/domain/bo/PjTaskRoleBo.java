package org.dromara.app.pj.domain.bo;

import org.dromara.app.pj.domain.PjTaskRole;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 任务角色业务对象 pj_task_role
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = PjTaskRole.class, reverseConvertGenerate = false)
public class PjTaskRoleBo extends BaseEntity {

    /**
     * 用户角色ID
     */
    @NotNull(message = "用户角色ID不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 任务id
     */
    @NotNull(message = "任务id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long taskId;

    /**
     * 角色id
     */
    @NotNull(message = "角色id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long roleId;


}
