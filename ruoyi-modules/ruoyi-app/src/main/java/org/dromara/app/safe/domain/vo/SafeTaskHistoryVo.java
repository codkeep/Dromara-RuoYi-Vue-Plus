package org.dromara.app.safe.domain.vo;

import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.app.safe.domain.SafeTaskHistory;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;

/**
 * 安全任务历史视图对象 safe_task_history
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = SafeTaskHistory.class)
public class SafeTaskHistoryVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @ExcelProperty(value = "主键ID")
    private Long id;

    @ExcelProperty(value = "项目id")
    private Long projectId;

    @ExcelProperty(value = "任务名称")
    private String taskName;

    @ExcelProperty(value = "任务类别")
    private Long taskType;

    @ExcelProperty(value = "执行频次字典项ID")
    private Long executeFrequencyId;

    @ExcelProperty(value = "任务状态")
    private Long taskStatus;

    @ExcelProperty(value = "任务描述")
    private String taskDesc;

    @ExcelProperty(value = "上次执行时间")
    private Date lastExecuteTime;

    @ExcelProperty(value = "归档年份")
    private Integer year;

    @ExcelProperty(value = "模板文件ID串")
    private String templateFileIds;

    @ExcelProperty(value = "备注")
    private String remark;
}
