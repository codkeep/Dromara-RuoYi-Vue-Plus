package org.dromara.app.safe.domain.bo;

import org.dromara.app.safe.domain.SafeTaskExecute;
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
 * 安全任务执行记录业务对象 safe_task_execute
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = SafeTaskExecute.class, reverseConvertGenerate = false)
public class SafeTaskExecuteBo extends BaseEntity {

    /**
     * 主键ID
     */
    @NotNull(message = "主键ID不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 安全任务ID
     */
    @NotNull(message = "安全任务ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long taskId;

    /**
     * 执行人员ID
     */
    private Long executorUserId;

    /**
     * 执行时间
     */
    @NotNull(message = "执行时间不能为空", groups = { AddGroup.class, EditGroup.class })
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
    @NotNull(message = "记录状态 1:已执行 2:已提交 3:已作废不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long recordStatus;

    /**
     * 备注
     */
    private String remark;


}
