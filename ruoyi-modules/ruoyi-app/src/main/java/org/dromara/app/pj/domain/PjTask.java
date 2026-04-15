package org.dromara.app.pj.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 任务主对象 pj_task
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("pj_task")
public class PjTask extends TenantEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 项目id
     */
    private Long projectId;

    /**
     * 任务名称
     */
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
