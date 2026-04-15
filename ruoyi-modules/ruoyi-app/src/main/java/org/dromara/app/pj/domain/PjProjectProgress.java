package org.dromara.app.pj.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 项目进度对象 pj_project_progress
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("pj_project_progress")
public class PjProjectProgress extends TenantEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id")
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

    /**
     * 版本号
     */
    @Version
    private Long version;

    /**
     * 删除标志（0代表存在 1代表删除）
     */
    @TableLogic
    private String delFlag;


}
