package org.dromara.app.co.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 合同收付款记录对象 co_contract_payment_record
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("co_contract_payment_record")
public class CoContractPaymentRecord extends TenantEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 合同ID
     */
    private Long contractId;

    /**
     * 记录类型 1:收款 2:付款
     */
    private Long recordType;

    /**
     * 实际日期
     */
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
    private String recordDesc;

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
