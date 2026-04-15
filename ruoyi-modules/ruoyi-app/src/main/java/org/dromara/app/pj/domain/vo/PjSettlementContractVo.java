package org.dromara.app.pj.domain.vo;

import org.dromara.app.pj.domain.PjSettlementContract;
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
 * 结算关联合同视图对象 pj_settlement_contract
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = PjSettlementContract.class)
public class PjSettlementContractVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @ExcelProperty(value = "主键ID")
    private Long id;

    /**
     * 结算记录ID
     */
    @ExcelProperty(value = "结算记录ID")
    private Long settlementRecordId;

    /**
     * 合同ID
     */
    @ExcelProperty(value = "合同ID")
    private Long contractId;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    private String remark;


}
