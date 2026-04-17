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
 * 安全任务历史对象 safe_task_history
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("safe_task_history")
@AutoMapper(target = SafeTask.class)
public class SafeTaskHistory extends TenantEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    @TableId(value = "id")
    private Long id;

    private Long projectId;

    private String taskName;

    private Long taskType;

    private Long executeFrequencyId;

    private Long taskStatus;

    private String taskDesc;

    private Date lastExecuteTime;

    private Integer year;

    private String templateFileIds;

    private String remark;

    @Version
    private Long version;

    @TableLogic
    private String delFlag;
}
