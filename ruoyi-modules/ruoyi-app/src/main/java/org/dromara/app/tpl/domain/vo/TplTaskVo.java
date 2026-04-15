package org.dromara.app.tpl.domain.vo;

import org.dromara.app.tpl.domain.TplTask;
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
 * 模板任务视图对象 tpl_task
 *
 * @author Lion Li
 * @date 2026-04-14
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = TplTask.class)
public class TplTaskVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @ExcelProperty(value = "主键ID")
    private Long id;

    /**
     * 文件夹ID
     */
    @ExcelProperty(value = "文件夹ID")
    private Long folderId;

    /**
     * 任务名称
     */
    @ExcelProperty(value = "任务名称")
    private String taskName;

    /**
     * 任务描述
     */
    @ExcelProperty(value = "任务描述")
    private String taskDesc;

    /**
     * 任务类型
     */
    @ExcelProperty(value = "任务类型")
    private String taskType;

    /**
     * 循环周期字典项ID
     */
    @ExcelProperty(value = "循环周期字典项ID")
    private Long cycleFrequencyId;

    /**
     * 任务优先级字典项ID
     */
    @ExcelProperty(value = "任务优先级字典项ID")
    private Long taskPriorityId;

    /**
     * 排序
     */
    @ExcelProperty(value = "排序")
    private Long sortNo;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    private String remark;


}
