package org.dromara.app.co.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.app.co.domain.CoContract;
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
 * 公司合同视图对象 co_contract
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = CoContract.class)
public class CoContractVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @ExcelProperty(value = "主键ID")
    private Long id;

    /**
     * 合同类型 1:公司合同 2:分包合同
     */
    @ExcelProperty(value = "合同类型 1:公司合同 2:分包合同")
    private Long contractCategory;

    /**
     * 合同名称
     */
    @ExcelProperty(value = "合同名称")
    private String contractName;

    /**
     * 合同编号
     */
    @ExcelProperty(value = "合同编号")
    private String contractCode;

    /**
     * 相关项目ID
     */
    @ExcelProperty(value = "相关项目ID")
    private Long projectId;

    /**
     * 结算id
     */
    @ExcelProperty(value = "结算id")
    private Long settlementId;

    /**
     * 合同类别字典项ID
     */
    @ExcelProperty(value = "合同类别字典项ID")
    private Long contractTypeId;

    /**
     * 合同总额(元)
     */
    @ExcelProperty(value = "合同总额(元)")
    private Long contractAmount;

    /**
     * 履约保证金(元)
     */
    @ExcelProperty(value = "履约保证金(元)")
    private Long performanceBondAmount;

    /**
     * 尾款金额(元)
     */
    @ExcelProperty(value = "尾款金额(元)")
    private Long tailAmount;

    /**
     * 尾款比例(%)
     */
    @ExcelProperty(value = "尾款比例(%)")
    private Long tailRatio;

    /**
     * 业主单位ID
     */
    @ExcelProperty(value = "业主单位ID")
    private Long ownerPartyId;

    /**
     * 业主联系人
     */
    @ExcelProperty(value = "业主联系人")
    private String ownerContactPerson;

    /**
     * 业主联系电话
     */
    @ExcelProperty(value = "业主联系电话")
    private String ownerContactPhone;

    /**
     * 乙方单位ID
     */
    @ExcelProperty(value = "乙方单位ID")
    private Long partyBId;

    /**
     * 项目资质单位ID
     */
    @ExcelProperty(value = "项目资质单位ID")
    private Long qualificationPartyId;

    /**
     * 项目负责人ID
     */
    @ExcelProperty(value = "项目负责人ID")
    private Long projectManagerId;

    /**
     * 签订日期
     */
    @ExcelProperty(value = "签订日期")
    private Date signDate;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    private String remark;


}
