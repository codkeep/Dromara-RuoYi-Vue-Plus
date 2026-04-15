package org.dromara.app.pj.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 结算关联合同对象 pj_settlement_contract
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("pj_settlement_contract")
public class PjSettlementContract extends TenantEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 结算记录ID
     */
    private Long settlementRecordId;

    /**
     * 合同ID
     */
    private Long contractId;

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
