package org.dromara.app.pj.domain.bo;

import org.dromara.app.pj.domain.PjSettlementRecord;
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
 * 项目结算记录业务对象 pj_settlement_record
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = PjSettlementRecord.class, reverseConvertGenerate = false)
public class PjSettlementRecordBo extends BaseEntity {

    /**
     * 主键ID
     */
    @NotNull(message = "主键ID不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 项目ID
     */
    private Long projectId;

    /**
     * 结算类型 1:收款金额结转(与甲方) 2:付款金额结转(与分包方)
     */
    @NotNull(message = "结算类型 1:收款金额结转(与甲方) 2:付款金额结转(与分包方)不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long settlementType;

    /**
     * 合同类型字典项ID
     */
    private Long contractTypeId;

    /**
     * 结算单位
     */
    @NotBlank(message = "结算单位不能为空", groups = { AddGroup.class, EditGroup.class })
    private String settlementCompany;

    /**
     * 结算日期
     */
    @NotNull(message = "结算日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date settlementDate;

    /**
     * 结算金额
     */
    private Long settlementAmount;

    /**
     * 结算金额单位
     */
    private String settlementAmountUnit;

    /**
     * 合同比例
     */
    private Long contractRatio;

    /**
     * 质保金比例
     */
    private Long retentionRatio;

    /**
     * 质保金金额
     */
    private Long retentionAmount;

    /**
     * 质保金金额单位
     */
    private String retentionAmountUnit;

    /**
     * 备注
     */
    private String remark;


}
