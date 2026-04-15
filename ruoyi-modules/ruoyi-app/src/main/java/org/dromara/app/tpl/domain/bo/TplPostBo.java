package org.dromara.app.tpl.domain.bo;

import org.dromara.app.tpl.domain.TplPost;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 模板岗位业务对象 tpl_post
 *
 * @author Lion Li
 * @date 2026-04-14
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = TplPost.class, reverseConvertGenerate = false)
public class TplPostBo extends BaseEntity {

    /**
     * 主键ID
     */
    @NotNull(message = "主键ID不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 模板ID
     */
    @NotNull(message = "模板类型ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long templateTypeId;

    /**
     * 岗位名称
     */
    @NotBlank(message = "岗位名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String postName;

    /**
     * 岗位描述
     */
    private String postDesc;

    /**
     * 排序
     */
    @NotNull(message = "排序不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long sortNo;

    /**
     * 备注
     */
    private String remark;


}
