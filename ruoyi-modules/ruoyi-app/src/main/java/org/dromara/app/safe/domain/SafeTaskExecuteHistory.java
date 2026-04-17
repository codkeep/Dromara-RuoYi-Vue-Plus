package org.dromara.app.safe.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.Version;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.common.tenant.core.TenantEntity;

import java.io.Serial;
import java.util.Date;

/**
 * 安全任务执行记录历史对象 safe_task_execute_history
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("safe_task_execute_history")
@AutoMapper(target = SafeTaskExecute.class)
public class SafeTaskExecuteHistory extends TenantEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    @TableId(value = "id")
    private Long id;

    private Long taskId;

    private Long executorUserId;

    private Date executeTime;

    private Integer year;

    private String executeContent;

    private String attachmentFileIds;

    private Long recordStatus;

    private String remark;

    @Version
    private Long version;

    @TableLogic
    private String delFlag;
}
