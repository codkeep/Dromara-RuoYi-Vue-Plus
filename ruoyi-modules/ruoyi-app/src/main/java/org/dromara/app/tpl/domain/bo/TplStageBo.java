package org.dromara.app.tpl.domain.bo;

import org.dromara.app.tpl.domain.TplStage;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 模板阶段业务对象 tpl_stage
 *
 * @author Lion Li
 * @date 2026-04-14
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = TplStage.class, reverseConvertGenerate = false)
public class TplStageBo extends BaseEntity {

    /**
     * 主键ID
     */
    @NotNull(message = "主键ID不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 模板ID
     */
    @NotNull(message = "模板ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long templateId;

    /**
     * 阶段名称
     */
    @NotBlank(message = "阶段名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String stageName;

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
