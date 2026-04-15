package org.dromara.app.pj.domain.bo;

import org.dromara.app.pj.domain.PjTask;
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
 * 任务主业务对象 pj_task
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = PjTask.class, reverseConvertGenerate = false)
public class PjTaskBo extends BaseEntity {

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
     * 任务描述
     */
    private String taskDesc;

    /**
     * 任务优先级字典项ID
     */
    private Long priorityId;

    /**
     * 关联文件夹ID
     */
    private Long folderId;

    /**
     * 循环频率字典项ID
     */
    private Long cycleFrequencyId;

    /**
     * 开始时间
     */
    private Date startTime;

    /**
     * 截止时间
     */
    private Date endTime;

    /**
     * 分配方式 1:按角色指派 2:指定人员
     */
    private Long assignMode;

    /**
     * 指派角色ID
     */
    private Long assignRoleId;

    /**
     * 指派人员ID
     */
    private Long assignUserId;

    /**
     * 任务状态 1:待执行 2:执行中 3:已完成 4:无需执行 5:已结束
     */
    private Long taskStatus;

    /**
     * 备注
     */
    private String remark;


}
