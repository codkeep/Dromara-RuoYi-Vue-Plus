package org.dromara.app.safe.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 安全任务主对象 safe_task
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("safe_task")
public class SafeTask extends TenantEntity {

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
