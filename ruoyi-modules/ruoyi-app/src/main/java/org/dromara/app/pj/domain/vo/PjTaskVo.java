package org.dromara.app.pj.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.app.pj.domain.PjTask;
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
 * 任务主视图对象 pj_task
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = PjTask.class)
public class PjTaskVo implements Serializable {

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
     * 任务描述
     */
    @ExcelProperty(value = "任务描述")
    private String taskDesc;

    /**
     * 任务优先级字典项ID
     */
    @ExcelProperty(value = "任务优先级字典项ID")
    private Long priorityId;

    /**
     * 关联文件夹ID
     */
    @ExcelProperty(value = "关联文件夹ID")
    private Long folderId;

    /**
     * 循环频率字典项ID
     */
    @ExcelProperty(value = "循环频率字典项ID")
    private Long cycleFrequencyId;

    /**
     * 开始时间
     */
    @ExcelProperty(value = "开始时间")
    private Date startTime;

    /**
     * 截止时间
     */
    @ExcelProperty(value = "截止时间")
    private Date endTime;

    /**
     * 分配方式 1:按角色指派 2:指定人员
     */
    @ExcelProperty(value = "分配方式 1:按角色指派 2:指定人员")
    private Long assignMode;

    /**
     * 指派角色ID
     */
    @ExcelProperty(value = "指派角色ID")
    private Long assignRoleId;

    /**
     * 指派人员ID
     */
    @ExcelProperty(value = "指派人员ID")
    private Long assignUserId;

    /**
     * 任务状态 1:待执行 2:执行中 3:已完成 4:无需执行 5:已结束
     */
    @ExcelProperty(value = "任务状态 1:待执行 2:执行中 3:已完成 4:无需执行 5:已结束")
    private Long taskStatus;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    private String remark;


}
