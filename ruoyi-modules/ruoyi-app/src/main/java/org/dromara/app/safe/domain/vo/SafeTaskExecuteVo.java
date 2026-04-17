package org.dromara.app.safe.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.app.safe.domain.SafeTaskExecute;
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
 * 安全任务执行记录视图对象 safe_task_execute
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = SafeTaskExecute.class)
public class SafeTaskExecuteVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @ExcelProperty(value = "主键ID")
    private Long id;

    /**
     * 安全任务ID
     */
    @ExcelProperty(value = "安全任务ID")
    private Long taskId;

    /**
     * 执行人员ID
     */
    @ExcelProperty(value = "执行人员ID")
    private Long executorUserId;

    /**
     * 执行时间
     */
    @ExcelProperty(value = "执行时间")
    private Date executeTime;

    /**
     * 执行内容
     */
    @ExcelProperty(value = "执行内容")
    private String executeContent;

    /**
     * 附件文件ID串
     */
    @ExcelProperty(value = "附件文件ID串")
    private String attachmentFileIds;

    /**
     * 记录状态 1:已执行 2:已提交 3:已作废
     */
    @ExcelProperty(value = "记录状态 1:已执行 2:已提交 3:已作废")
    private Long recordStatus;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    private String remark;


}
