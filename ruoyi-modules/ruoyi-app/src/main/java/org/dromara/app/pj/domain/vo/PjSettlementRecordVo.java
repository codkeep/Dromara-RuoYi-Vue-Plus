package org.dromara.app.pj.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.app.pj.domain.PjSettlementRecord;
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
 * 项目结算记录视图对象 pj_settlement_record
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = PjSettlementRecord.class)
public class PjSettlementRecordVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @ExcelProperty(value = "主键ID")
    private Long id;

    /**
     * 项目ID
     */
    @ExcelProperty(value = "项目ID")
    private Long projectId;

    /**
     * 结算类型 1:收款金额结转(与甲方) 2:付款金额结转(与分包方)
     */
    @ExcelProperty(value = "结算类型 1:收款金额结转(与甲方) 2:付款金额结转(与分包方)")
    private Long settlementType;

    /**
     * 合同类型字典项ID
     */
    @ExcelProperty(value = "合同类型字典项ID")
    private Long contractTypeId;

    /**
     * 结算单位
     */
    @ExcelProperty(value = "结算单位")
    private String settlementCompany;

    /**
     * 结算日期
     */
    @ExcelProperty(value = "结算日期")
    private Date settlementDate;

    /**
     * 结算金额
     */
    @ExcelProperty(value = "结算金额")
    private Long settlementAmount;

    /**
     * 结算金额单位
     */
    @ExcelProperty(value = "结算金额单位")
    private String settlementAmountUnit;

    /**
     * 合同比例
     */
    @ExcelProperty(value = "合同比例")
    private Long contractRatio;

    /**
     * 质保金比例
     */
    @ExcelProperty(value = "质保金比例")
    private Long retentionRatio;

    /**
     * 质保金金额
     */
    @ExcelProperty(value = "质保金金额")
    private Long retentionAmount;

    /**
     * 质保金金额单位
     */
    @ExcelProperty(value = "质保金金额单位")
    private String retentionAmountUnit;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    private String remark;


}
