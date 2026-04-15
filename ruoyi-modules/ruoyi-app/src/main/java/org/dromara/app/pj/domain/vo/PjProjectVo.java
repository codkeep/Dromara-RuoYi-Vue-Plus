package org.dromara.app.pj.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.app.pj.domain.PjProject;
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
 * 项目信息视图对象 pj_project
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = PjProject.class)
public class PjProjectVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @ExcelProperty(value = "主键ID")
    private Long id;

    /**
     * 年份
     */
    @ExcelProperty(value = "年份")
    private Long year;

    /**
     * 项目编号，自动生成
     */
    @ExcelProperty(value = "项目编号，自动生成")
    private String projectCode;

    /**
     * 项目名称
     */
    @ExcelProperty(value = "项目名称")
    private String projectName;

    /**
     * 模板类型ID
     */
    @ExcelProperty(value = "模板类型ID")
    private Long templateTypeId;

    /**
     * 模板ID
     */
    @ExcelProperty(value = "模板ID")
    private Long templateId;

    /**
     * 建设单位
     */
    @ExcelProperty(value = "建设单位")
    private String constructionUnit;

    /**
     * 联系人
     */
    @ExcelProperty(value = "联系人")
    private String contactPerson;

    /**
     * 联系电话
     */
    @ExcelProperty(value = "联系电话")
    private String contactPhone;

    /**
     * 资质单位
     */
    @ExcelProperty(value = "资质单位")
    private String qualificationUnit;

    /**
     * 获取方式字典项ID
     */
    @ExcelProperty(value = "获取方式字典项ID")
    private Long acquisitionMethodId;

    /**
     * 合同金额（元）
     */
    @ExcelProperty(value = "合同金额", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "元=")
    private Long contractAmount;

    /**
     * 结算金额（元）
     */
    @ExcelProperty(value = "结算金额", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "元=")
    private Long settlementAmount;

    /**
     * 已收款金额（元）
     */
    @ExcelProperty(value = "已收款金额", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "元=")
    private Long receivedAmount;

    /**
     * 合同签订日期
     */
    @ExcelProperty(value = "合同签订日期")
    private Date contractSignDate;

    /**
     * 工期（天）
     */
    @ExcelProperty(value = "工期", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "天=")
    private Long durationDays;

    /**
     * 实施开始日期
     */
    @ExcelProperty(value = "实施开始日期")
    private Date implementationStartDate;

    /**
     * 实施结束日期
     */
    @ExcelProperty(value = "实施结束日期")
    private Date implementationEndDate;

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
     * 项目实施阶段字典项ID
     */
    @ExcelProperty(value = "项目实施阶段字典项ID")
    private Long implementationStageId;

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
     * 项目负责人ID
     */
    @ExcelProperty(value = "项目负责人ID")
    private Long projectDirectorId;

    /**
     * 技术负责人ID
     */
    @ExcelProperty(value = "技术负责人ID")
    private Long technicalDirectorId;

    /**
     * 是否备案：0否 1是
     */
    @ExcelProperty(value = "是否备案：0否 1是")
    private Long isArchived;

    /**
     * 资料备案日期
     */
    @ExcelProperty(value = "资料备案日期")
    private Date archiveDate;

    /**
     * 资料备案人ID
     */
    @ExcelProperty(value = "资料备案人ID")
    private Long archiverId;

    /**
     * 备案编号
     */
    @ExcelProperty(value = "备案编号")
    private String archiveNo;

    /**
     * 项目地址
     */
    @ExcelProperty(value = "项目地址")
    private String projectAddress;

    /**
     * 项目规模字典项ID
     */
    @ExcelProperty(value = "项目规模字典项ID")
    private Long projectScaleId;

    /**
     * 重要性级别字典项ID
     */
    @ExcelProperty(value = "重要性级别字典项ID")
    private Long importanceLevelId;

    /**
     * 资金来源字典项ID
     */
    @ExcelProperty(value = "资金来源字典项ID")
    private Long fundSourceId;

    /**
     * 是否重点项目：0否 1是
     */
    @ExcelProperty(value = "是否重点项目：0否 1是")
    private Long isKeyProject;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    private String remark;


}
