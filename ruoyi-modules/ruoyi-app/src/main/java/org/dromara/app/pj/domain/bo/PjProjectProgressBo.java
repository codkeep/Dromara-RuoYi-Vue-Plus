package org.dromara.app.pj.domain.bo;

import org.dromara.app.pj.domain.PjProjectProgress;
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
 * 项目进度业务对象 pj_project_progress
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = PjProjectProgress.class, reverseConvertGenerate = false)
public class PjProjectProgressBo extends BaseEntity {

    /**
     * 主键ID
     */
    @NotNull(message = "主键ID不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 项目ID
     */
    private Long projectId;

    /**
     * 项目进度值
     */
    private Long projectProgress;

    /**
     * 项目状态字典项ID
     */
    private Long projectStatusId;

    /**
     * 当前阶段字典项ID
     */
    private Long currentStageId;

    /**
     * 预计完成日期
     */
    private Date expectedFinishDate;

    /**
     * 剩余工期（天）
     */
    private Long remainingDurationDays;

    /**
     * 备注
     */
    private String remark;


}
