package org.dromara.app.safe.domain.vo;

import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.app.safe.domain.SafeTaskExecuteHistory;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;

/**
 * 安全任务执行记录历史视图对象 safe_task_execute_history
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = SafeTaskExecuteHistory.class)
public class SafeTaskExecuteHistoryVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @ExcelProperty(value = "主键ID")
    private Long id;

    @ExcelProperty(value = "安全任务ID")
    private Long taskId;

    @ExcelProperty(value = "执行人员ID")
    private Long executorUserId;

    @ExcelProperty(value = "执行时间")
    private Date executeTime;

    @ExcelProperty(value = "归档年份")
    private Integer year;

    @ExcelProperty(value = "执行内容")
    private String executeContent;

    @ExcelProperty(value = "附件文件ID串")
    private String attachmentFileIds;

    @ExcelProperty(value = "记录状态")
    private Long recordStatus;

    @ExcelProperty(value = "备注")
    private String remark;
}
