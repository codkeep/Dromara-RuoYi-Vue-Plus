package org.dromara.app.pj.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.app.pj.domain.PjTaskRecord;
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
 * 任务处理记录视图对象 pj_task_record
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = PjTaskRecord.class)
public class PjTaskRecordVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @ExcelProperty(value = "主键ID")
    private Long id;

    /**
     * 任务ID
     */
    @ExcelProperty(value = "任务ID")
    private Long taskId;

    /**
     * 处理类型 1:执行 2:无需执行
     */
    @ExcelProperty(value = "处理类型 1:执行 2:无需执行")
    private Long handleType;

    /**
     * 处理人ID
     */
    @ExcelProperty(value = "处理人ID")
    private Long handleUserId;

    /**
     * 处理时间
     */
    @ExcelProperty(value = "处理时间")
    private Date handleTime;

    /**
     * 处理说明/无需执行原因
     */
    @ExcelProperty(value = "处理说明/无需执行原因")
    private String handleDesc;

    /**
     * 下次提醒时间
     */
    @ExcelProperty(value = "下次提醒时间")
    private Date nextRemindTime;

    /**
     * 是否结束循环 0:否 1:是
     */
    @ExcelProperty(value = "是否结束循环 0:否 1:是")
    private Long isCycleEnd;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    private String remark;


}
