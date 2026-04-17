package org.dromara.app.safe.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 安全任务执行记录对象 safe_task_execute
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("safe_task_execute")
public class SafeTaskExecute extends TenantEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 安全任务ID
     */
    private Long taskId;

    /**
     * 执行人员ID
     */
    private Long executorUserId;

    /**
     * 执行时间
     */
    private Date executeTime;

    /**
     * 执行内容
     */
    private String executeContent;

    /**
     * 附件文件ID串
     */
    private String attachmentFileIds;

    /**
     * 记录状态 1:已执行 2:已提交 3:已作废
     */
    private Long recordStatus;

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
