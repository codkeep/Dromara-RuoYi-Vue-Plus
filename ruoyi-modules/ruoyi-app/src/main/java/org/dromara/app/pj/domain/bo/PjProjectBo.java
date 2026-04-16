package org.dromara.app.pj.domain.bo;

import org.dromara.app.pj.domain.PjProject;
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
 * 项目信息业务对象 pj_project
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = PjProject.class, reverseConvertGenerate = false)
public class PjProjectBo extends BaseEntity {

    /**
     * 主键ID
     */
    @NotNull(message = "主键ID不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 年份
     */
    private Long year;

    /**
     * 项目编号，自动生成
     */
    private String projectCode;

    /**
     * 项目名称
     */
    private String projectName;

    /**
     * 模板类型ID
     */
    private Long templateTypeId;

    /**
     * 模板ID
     */
    private Long templateId;

    /**
     * 建设单位
     */
    private String constructionUnit;

    /**
     * 联系人
     */
    private String contactPerson;

    /**
     * 联系电话
     */
    private String contactPhone;

    /**
     * 资质单位
     */
    private String qualificationUnit;

    /**
     * 获取方式字典项ID
     */
    private Long acquisitionMethodId;

    /**
     * 合同金额（元）
     */
    private Long contractAmount;

    /**
     * 结算金额（元）
     */
    private Long settlementAmount;

    /**
     * 已收款金额（元）
     */
    private Long receivedAmount;

    /**
     * 合同签订日期
     */
    private Date contractSignDate;

    /**
     * 工期（天）
     */
    private Long durationDays;

    /**
     * 实施开始日期
     */
    private Date implementationStartDate;

    /**
     * 实施结束日期
     */
    private Date implementationEndDate;

    /**
     * 预计完成日期
     */
    private Date expectedFinishDate;

    /**
     * 剩余工期（天）
     */
    private Long remainingDurationDays;

    /**
     * 项目实施阶段字典项ID
     */
    private Long implementationStageId;

    /**
     * 项目进度值
     */
    private Long projectProgress;

    /**
     * 项目状态字典项ID
     */
    private Long projectStatusId;

    /**
     * 当前阶段字典项ID
     */
    private Long currentStageId;

    /**
     * 项目负责人ID
     */
    private Long projectDirectorId;

    /**
     * 技术负责人ID
     */
    private Long technicalDirectorId;

    /**
     * 是否备案：0否 1是
     */
    private Long isArchived;

    /**
     * 资料备案日期
     */
    private Date archiveDate;

    /**
     * 资料备案人ID
     */
    private Long archiverId;

    /**
     * 备案编号
     */
    private String archiveNo;

    /**
     * 项目地址
     */
    private String projectAddress;

    /**
     * 项目规模字典项ID
     */
    private Long projectScaleId;

    /**
     * 重要性级别字典项ID
     */
    private Long importanceLevelId;

    /**
     * 资金来源字典项ID
     */
    private Long fundSourceId;

    /**
     * 是否重点项目：0否 1是
     */
    private Long isKeyProject;

    /**
     * 备注
     */
    private String remark;

    /**
     * 相关方ID（查询：通过合同关联到该相关方的项目）
     */
    private Long relatedPartyId;

}
