package org.dromara.app.pj.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 项目结算记录对象 pj_settlement_record
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("pj_settlement_record")
public class PjSettlementRecord extends TenantEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 项目ID
     */
    private Long projectId;

    /**
     * 结算类型 1:收款金额结转(与甲方) 2:付款金额结转(与分包方)
     */
    private Long settlementType;

    /**
     * 合同类型字典项ID
     */
    private Long contractTypeId;

    /**
     * 结算单位
     */
    private String settlementCompany;

    /**
     * 结算日期
     */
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
