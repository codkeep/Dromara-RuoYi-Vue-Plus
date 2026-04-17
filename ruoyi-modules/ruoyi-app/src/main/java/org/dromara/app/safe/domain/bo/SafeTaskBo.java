package org.dromara.app.safe.domain.bo;

import org.dromara.app.safe.domain.SafeTask;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * 安全任务主业务对象 safe_task
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = SafeTask.class, reverseConvertGenerate = false)
public class SafeTaskBo extends BaseEntity {

    /**
     * 主键ID
     */
    @NotNull(message = "主键ID不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 项目id
     */
    private Long projectId;

    /**
     * 任务名称
     */
    @NotBlank(message = "任务名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String taskName;

    /**
     * 任务类别
     */
    private Long taskType;

    /**
     * 执行频次字典项ID
     */
    private Long executeFrequencyId;

    /**
     * 任务状态 1:待执行 2:执行中 3:已完成 4:已关闭
     */
    @NotNull(message = "任务状态 1:待执行 2:执行中 3:已完成 4:已关闭不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long taskStatus;

    /**
     * 任务描述
     */
    private String taskDesc;

    /**
     * 上次执行时间
     */
    private Date lastExecuteTime;

    /**
     * 模板文件ID串
     */
    private String templateFileIds;

    /**
     * 备注
     */
    private String remark;


}
