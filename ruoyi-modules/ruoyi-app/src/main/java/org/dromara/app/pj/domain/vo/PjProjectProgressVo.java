package org.dromara.app.pj.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.app.pj.domain.PjProjectProgress;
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
 * 项目进度视图对象 pj_project_progress
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = PjProjectProgress.class)
public class PjProjectProgressVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @ExcelProperty(value = "主键ID")
    private Long id;

    /**
     * 项目ID
     */
    @ExcelProperty(value = "项目ID")
    private Long projectId;

    /**
     * 项目进度值
     */
    @ExcelProperty(value = "项目进度值")
    private Long projectProgress;

    /**
     * 项目状态字典项ID
     */
    @ExcelProperty(value = "项目状态字典项ID")
    private Long projectStatusId;

    /**
     * 当前阶段字典项ID
     */
    @ExcelProperty(value = "当前阶段字典项ID")
    private Long currentStageId;

    /**
     * 预计完成日期
     */
    @ExcelProperty(value = "预计完成日期")
    private Date expectedFinishDate;

    /**
     * 剩余工期（天）
     */
    @ExcelProperty(value = "剩余工期", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "天=")
    private Long remainingDurationDays;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    private String remark;


}
