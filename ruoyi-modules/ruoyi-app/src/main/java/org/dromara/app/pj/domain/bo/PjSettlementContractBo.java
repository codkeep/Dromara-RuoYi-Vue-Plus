package org.dromara.app.pj.domain.bo;

import org.dromara.app.pj.domain.PjSettlementContract;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 结算关联合同业务对象 pj_settlement_contract
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = PjSettlementContract.class, reverseConvertGenerate = false)
public class PjSettlementContractBo extends BaseEntity {

    /**
     * 主键ID
     */
    @NotNull(message = "主键ID不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 结算记录ID
     */
    @NotNull(message = "结算记录ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long settlementRecordId;

    /**
     * 合同ID
     */
    @NotNull(message = "合同ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long contractId;

    /**
     * 备注
     */
    private String remark;


}
