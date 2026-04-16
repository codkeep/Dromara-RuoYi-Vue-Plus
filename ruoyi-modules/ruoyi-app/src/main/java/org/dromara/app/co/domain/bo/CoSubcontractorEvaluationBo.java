package org.dromara.app.co.domain.bo;

import org.dromara.app.co.domain.CoSubcontractorEvaluation;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * 分包商综合评价业务对象 co_subcontractor_evaluation
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = CoSubcontractorEvaluation.class, reverseConvertGenerate = false)
public class CoSubcontractorEvaluationBo extends BaseEntity {

    /**
     * 主键ID
     */
    @NotNull(message = "主键ID不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 分包商名称
     */
    @NotBlank(message = "分包商名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String subcontractorName;

    /**
     * 合同ID
     */
    private Long contractId;

    /**
     * 质量评分
     */
    private Long qualityScore;

    /**
     * 安全评分
     */
    private Long safetyScore;

    /**
     * 工期评分
     */
    private Long scheduleScore;

    /**
     * 综合评分
     */
    private Long totalScore;

    /**
     * 评价等级，如优、良、中、差
     */
    private String evaluationLevel;

    /**
     * 评价内容
     */
    private String evaluationContent;

    /**
     * 评价人ID
     */
    private Long evaluatorUserId;

    /**
     * 评价时间
     */
    private Date evaluationTime;

    /**
     * 备注
     */
    private String remark;


}
