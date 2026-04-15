package org.dromara.app.pj.domain.bo;

import org.dromara.app.pj.domain.PjPermission;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 项目权限业务对象 pj_permission
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = PjPermission.class, reverseConvertGenerate = false)
public class PjPermissionBo extends BaseEntity {

    /**
     * 主键ID
     */
    @NotNull(message = "主键ID不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 权限名称
     */
    @NotBlank(message = "权限名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String name;

    /**
     * 权限编码
     */
    private String code;

    /**
     * 权限类型
     */
    private Long type;

    /**
     * 状态
     */
    private Long status;

    /**
     * 备注
     */
    private String remark;


}
