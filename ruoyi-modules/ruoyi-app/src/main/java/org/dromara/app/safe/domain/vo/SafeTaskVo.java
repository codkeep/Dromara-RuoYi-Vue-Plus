package org.dromara.app.safe.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.app.safe.domain.SafeTask;
import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;



/**
 * 安全任务主视图对象 safe_task
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = SafeTask.class)
public class SafeTaskVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @ExcelProperty(value = "主键ID")
    private Long id;

    /**
     * 项目id
     */
    @ExcelProperty(value = "项目id")
    private Long projectId;

    /**
     * 任务名称
     */
    @ExcelProperty(value = "任务名称")
    private String taskName;

    /**
     * 任务类别
     */
    @ExcelProperty(value = "任务类别")
    private Long taskType;

    /**
     * 执行频次字典项ID
     */
    @ExcelProperty(value = "执行频次字典项ID")
    private Long executeFrequencyId;

    /**
     * 任务状态 1:待执行 2:执行中 3:已完成 4:已关闭
     */
    @ExcelProperty(value = "任务状态 1:待执行 2:执行中 3:已完成 4:已关闭")
    private Long taskStatus;

    /**
     * 任务描述
     */
    @ExcelProperty(value = "任务描述")
    private String taskDesc;

    /**
     * 上次执行时间
     */
    @ExcelProperty(value = "上次执行时间")
    private Date lastExecuteTime;

    /**
     * 模板文件ID串
     */
    @ExcelProperty(value = "模板文件ID串")
    private String templateFileIds;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    private String remark;


}
