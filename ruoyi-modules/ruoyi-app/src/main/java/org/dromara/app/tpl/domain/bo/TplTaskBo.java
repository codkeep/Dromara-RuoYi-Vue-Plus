package org.dromara.app.tpl.domain.bo;

import org.dromara.app.tpl.domain.TplTask;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 模板任务业务对象 tpl_task
 *
 * @author Lion Li
 * @date 2026-04-14
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = TplTask.class, reverseConvertGenerate = false)
public class TplTaskBo extends BaseEntity {

    /**
     * 主键ID
     */
    @NotNull(message = "主键ID不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 文件夹ID
     */
    @NotNull(message = "文件夹ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long folderId;

    /**
     * 任务名称
     */
    @NotBlank(message = "任务名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String taskName;

    /**
     * 任务描述
     */
    private String taskDesc;

    /**
     * 任务类型
     */
    private String taskType;

    /**
     * 循环周期字典项ID
     */
    private Long cycleFrequencyId;

    /**
     * 任务优先级字典项ID
     */
    private Long taskPriorityId;

    /**
     * 排序
     */
    private Long sortNo;

    /**
     * 备注
     */
    private String remark;


}
