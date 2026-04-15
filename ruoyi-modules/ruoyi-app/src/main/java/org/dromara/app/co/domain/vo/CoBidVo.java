package org.dromara.app.co.domain.vo;

import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.app.co.domain.CoBid;
import org.dromara.common.translation.annotation.Translation;
import org.dromara.common.translation.constant.TransConstant;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
/**
 * 投标主视图对象 co_bid
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = CoBid.class)
public class CoBidVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @ExcelProperty(value = "主键ID")
    private Long id;

    /**
     * 项目名称
     */
    @ExcelProperty(value = "项目名称")
    private String projectName;

    /**
     * 项目编号
     */
    @ExcelProperty(value = "项目编号")
    private String projectCode;

    /**
     * 招标单位
     */
    @ExcelProperty(value = "招标单位")
    private String tenderUnit;

    /**
     * 招标单位联系人
     */
    @ExcelProperty(value = "招标单位联系人")
    private String tenderUnitContactPerson;

    /**
     * 招标单位联系电话
     */
    @ExcelProperty(value = "招标单位联系电话")
    private String tenderUnitContactPhone;

    /**
     * 招标代理机构
     */
    @ExcelProperty(value = "招标代理机构")
    private String tenderAgency;

    /**
     * 招标代理联系人
     */
    @ExcelProperty(value = "招标代理联系人")
    private String tenderAgencyContactPerson;

    /**
     * 招标代理电话
     */
    @ExcelProperty(value = "招标代理电话")
    private String tenderAgencyPhone;

    /**
     * 项目负责人ID
     */
    @ExcelProperty(value = "项目负责人ID")
    private Long projectManagerId;

    /**
     * 项目负责人
     */
    @Translation(type = TransConstant.USER_ID_TO_NICKNAME, mapper = "projectManagerId")
    private String projectManagerName;

    /**
     * 项目描述
     */
    @ExcelProperty(value = "项目描述")
    private String projectDesc;

    /**
     * 报名截止时间
     */
    @ExcelProperty(value = "报名截止时间")
    private Date registrationDeadline;

    /**
     * 开标日期
     */
    @ExcelProperty(value = "开标日期")
    private Date bidOpenTime;

    /**
     * 报价情况
     */
    @ExcelProperty(value = "报价情况")
    private String quoteInfo;

    /**
     * 投标状态字典项ID
     */
    @ExcelProperty(value = "投标状态字典项ID")
    private Long bidStatusId;

    /**
     * 投标状态
     */
    @Translation(type = TransConstant.DICT_TYPE_TO_LABEL, mapper = "bidStatusId", other = "co_bid_status")
    private String bidStatusName;

    /**
     * 保证金金额
     */
    @ExcelProperty(value = "保证金金额")
    private BigDecimal bidBondAmount;

    /**
     * 保证金形式字典项ID
     */
    @ExcelProperty(value = "保证金形式字典项ID")
    private Long bidBondFormId;

    /**
     * 保证金形式
     */
    @Translation(type = TransConstant.DICT_TYPE_TO_LABEL, mapper = "bidBondFormId", other = "co_bid_bond_form")
    private String bidBondFormName;

    /**
     * 保证金状态字典项ID
     */
    @ExcelProperty(value = "保证金状态字典项ID")
    private Long bidBondStatusId;

    /**
     * 保证金状态
     */
    @Translation(type = TransConstant.DICT_TYPE_TO_LABEL, mapper = "bidBondStatusId", other = "co_bid_bond_status")
    private String bidBondStatusName;

    /**
     * 附件OSS ID串
     */
    @ExcelProperty(value = "附件OSS ID串")
    private String attachmentOssIds;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    private String remark;


}
