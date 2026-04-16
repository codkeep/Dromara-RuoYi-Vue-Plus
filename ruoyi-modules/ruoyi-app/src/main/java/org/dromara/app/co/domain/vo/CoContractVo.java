package org.dromara.app.co.domain.vo;

import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.app.co.domain.CoContract;
import org.dromara.common.translation.annotation.Translation;
import org.dromara.common.translation.constant.TransConstant;

import java.io.Serial;
import java.math.BigDecimal;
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
     * 合同类别名称
     */
    @Translation(type = TransConstant.DICT_TYPE_TO_LABEL, mapper = "contractTypeId", other = "co_contract_type")
    private String contractTypeName;

    /**
     * 合同状态 1:草稿 2:生效 3:完成 4:终止
     */
    @ExcelProperty(value = "合同状态")
    private Long contractStatus;

    /**
     * 合同状态名称
     */
    @Translation(type = TransConstant.DICT_TYPE_TO_LABEL, mapper = "contractStatus", other = "co_contract_status")
    private String contractStatusName;

    /**
     * 合同总额(元)
     */
    @ExcelProperty(value = "合同总额(元)")
    private BigDecimal contractAmount;

    /**
     * 履约保证金(元)
     */
    @ExcelProperty(value = "履约保证金(元)")
    private BigDecimal performanceBondAmount;

    /**
     * 尾款金额(元)
     */
    @ExcelProperty(value = "尾款金额(元)")
    private BigDecimal tailAmount;

    /**
     * 尾款比例(%)
     */
    @ExcelProperty(value = "尾款比例(%)")
    private BigDecimal tailRatio;

    /**
     * 业主单位ID
     */
    @ExcelProperty(value = "业主单位ID")
    private Long ownerPartyId;

    /**
     * 业主单位名称
     */
    private String ownerPartyName;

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
     * 乙方/实施单位名称
     */
    private String partyBName;

    /**
     * 项目资质单位ID
     */
    @ExcelProperty(value = "项目资质单位ID")
    private Long qualificationPartyId;

    /**
     * 项目资质单位名称
     */
    private String qualificationPartyName;

    /**
     * 项目负责人ID
     */
    @ExcelProperty(value = "项目负责人ID")
    private Long projectManagerId;

    /**
     * 项目负责人名称
     */
    @Translation(type = TransConstant.USER_ID_TO_NICKNAME, mapper = "projectManagerId")
    private String projectManagerName;

    /**
     * 签订日期
     */
    @ExcelProperty(value = "签订日期")
    private Date signDate;

    /**
     * 相关项目名称
     */
    private String projectName;

    /**
     * 有效期限
     */
    private Date validUntil;

    /**
     * 已收款金额
     */
    private BigDecimal receivedAmount;

    /**
     * 已付款金额
     */
    private BigDecimal paidAmount;

    /**
     * 应收款
     */
    private BigDecimal receivableAmount;

    /**
     * 应付款
     */
    private BigDecimal payableAmount;

    /**
     * 收款进度(%)
     */
    private BigDecimal receiptProgress;

    /**
     * 付款进度(%)
     */
    private BigDecimal paymentProgress;

    /**
     * 项目结算金额
     */
    private BigDecimal settlementAmount;

    /**
     * 结算比例(%)
     */
    private BigDecimal settlementRatio;

    /**
     * 质量质保金
     */
    private BigDecimal qualityBondAmount;

    /**
     * 质保金比例(%)
     */
    private BigDecimal qualityBondRatio;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    private String remark;

    @ExcelProperty(value = "创建时间")
    private Date createTime;

    @ExcelProperty(value = "更新时间")
    private Date updateTime;


}
