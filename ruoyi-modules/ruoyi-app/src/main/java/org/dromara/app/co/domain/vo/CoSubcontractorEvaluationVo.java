package org.dromara.app.co.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.app.co.domain.CoSubcontractorEvaluation;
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
 * 分包商综合评价视图对象 co_subcontractor_evaluation
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = CoSubcontractorEvaluation.class)
public class CoSubcontractorEvaluationVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @ExcelProperty(value = "主键ID")
    private Long id;

    /**
     * 分包商名称
     */
    @ExcelProperty(value = "分包商名称")
    private String subcontractorName;

    /**
     * 合同ID
     */
    @ExcelProperty(value = "合同ID")
    private Long contractId;

    /**
     * 质量评分
     */
    @ExcelProperty(value = "质量评分")
    private Long qualityScore;

    /**
     * 安全评分
     */
    @ExcelProperty(value = "安全评分")
    private Long safetyScore;

    /**
     * 工期评分
     */
    @ExcelProperty(value = "工期评分")
    private Long scheduleScore;

    /**
     * 综合评分
     */
    @ExcelProperty(value = "综合评分")
    private Long totalScore;

    /**
     * 评价等级，如优、良、中、差
     */
    @ExcelProperty(value = "评价等级，如优、良、中、差")
    private String evaluationLevel;

    /**
     * 评价内容
     */
    @ExcelProperty(value = "评价内容")
    private String evaluationContent;

    /**
     * 评价人ID
     */
    @ExcelProperty(value = "评价人ID")
    private Long evaluatorUserId;

    /**
     * 评价时间
     */
    @ExcelProperty(value = "评价时间")
    private Date evaluationTime;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    private String remark;


}
