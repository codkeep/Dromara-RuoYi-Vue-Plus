package org.dromara.app.pj.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.app.pj.domain.PjConstructionLog;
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
 * 施工日志视图对象 pj_construction_log
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = PjConstructionLog.class)
public class PjConstructionLogVo implements Serializable {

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
     * 日期
     */
    @ExcelProperty(value = "日期")
    private Date logDate;

    /**
     * 天气字典项ID
     */
    @ExcelProperty(value = "天气字典项ID")
    private Long weatherId;

    /**
     * 工作内容
     */
    @ExcelProperty(value = "工作内容")
    private String workContent;

    /**
     * 投入人力
     */
    @ExcelProperty(value = "投入人力")
    private Long laborInputCount;

    /**
     * 设备情况
     */
    @ExcelProperty(value = "设备情况")
    private String equipmentUsage;

    /**
     * 进度情况
     */
    @ExcelProperty(value = "进度情况")
    private String progressStatus;

    /**
     * 填报人ID
     */
    @ExcelProperty(value = "填报人ID")
    private Long reportUserId;

    /**
     * 质量情况
     */
    @ExcelProperty(value = "质量情况")
    private String qualityStatus;

    /**
     * 安全情况
     */
    @ExcelProperty(value = "安全情况")
    private String safetyStatus;

    /**
     * 问题记录
     */
    @ExcelProperty(value = "问题记录")
    private String issueRecord;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    private String remark;


}
