package org.dromara.app.co.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.app.co.domain.CoContractPaymentRecord;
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
 * 合同收付款记录视图对象 co_contract_payment_record
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = CoContractPaymentRecord.class)
public class CoContractPaymentRecordVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @ExcelProperty(value = "主键ID")
    private Long id;

    /**
     * 合同ID
     */
    @ExcelProperty(value = "合同ID")
    private Long contractId;

    /**
     * 记录类型 1:收款 2:付款
     */
    @ExcelProperty(value = "记录类型 1:收款 2:付款")
    private Long recordType;

    /**
     * 实际日期
     */
    @ExcelProperty(value = "实际日期")
    private Date actualDate;

    /**
     * 实际金额(元)
     */
    @ExcelProperty(value = "实际金额(元)")
    private Long actualAmount;

    /**
     * 收/付款方式字典项ID
     */
    @ExcelProperty(value = "收/付款方式字典项ID")
    private Long paymentMethodId;

    /**
     * 凭证号
     */
    @ExcelProperty(value = "凭证号")
    private String voucherNo;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    private String remark;


}
