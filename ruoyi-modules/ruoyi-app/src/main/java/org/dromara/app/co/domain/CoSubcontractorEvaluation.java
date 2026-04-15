package org.dromara.app.co.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 分包商综合评价对象 co_subcontractor_evaluation
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("co_subcontractor_evaluation")
public class CoSubcontractorEvaluation extends TenantEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 分包商名称
     */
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

    /**
     * 版本号
     */
    @Version
    private Long version;

    /**
     * 删除标志（0代表存在 1代表删除）
     */
    @TableLogic
    private String delFlag;


}
