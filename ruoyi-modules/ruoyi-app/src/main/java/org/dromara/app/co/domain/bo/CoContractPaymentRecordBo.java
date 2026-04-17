package org.dromara.app.co.domain.bo;

import org.dromara.app.co.domain.CoContractPaymentRecord;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 合同收付款记录业务对象 co_contract_payment_record
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = CoContractPaymentRecord.class, reverseConvertGenerate = false)
public class CoContractPaymentRecordBo extends BaseEntity {

    /**
     * 主键ID
     */
    @NotNull(message = "主键ID不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 合同ID
     */
    @NotNull(message = "合同ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long contractId;

    /**
     * 记录类型 1:收款 2:付款
     */
    @NotNull(message = "记录类型 1:收款 2:付款不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long recordType;

    /**
     * 实际日期
     */
    @NotNull(message = "实际日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date actualDate;

    /**
     * 实际金额(元)
     */
    private BigDecimal actualAmount;

    /**
     * 收/付款方式字典项ID
     */
    private Long paymentMethodId;

    /**
     * 凭证号
     */
    private String voucherNo;

    /**
     * 收/付款说明
     */
    @NotBlank(message = "收/付款说明不能为空", groups = { AddGroup.class, EditGroup.class })
    private String recordDesc;

    /**
     * 备注
     */
    private String remark;


}
