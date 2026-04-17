package org.dromara.app.ep.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.app.ep.domain.EpEquipment;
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
 * 资产主视图对象 ep_equipment
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = EpEquipment.class)
public class EpEquipmentVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @ExcelProperty(value = "主键ID")
    private Long id;

    /**
     * 资产编号
     */
    @ExcelProperty(value = "资产编号")
    private String assetCode;

    /**
     * 资产名称
     */
    @ExcelProperty(value = "资产名称")
    private String assetName;

    /**
     * 资产类别字典项ID
     */
    @ExcelProperty(value = "资产类别字典项ID")
    private Long assetCategoryId;

    /**
     * 资产类别名称
     */
    private String assetCategoryName;

    /**
     * 规格型号
     */
    @ExcelProperty(value = "规格型号")
    private String specModel;

    /**
     * 购买日期
     */
    @ExcelProperty(value = "购买日期")
    private Date purchaseDate;

    /**
     * 购入金额(万元)
     */
    @ExcelProperty(value = "购入金额(万元)")
    private Long purchaseAmount;

    /**
     * 原值(万元)
     */
    @ExcelProperty(value = "原值(万元)")
    private Long originalValue;

    /**
     * 现值(万元)
     */
    @ExcelProperty(value = "现值(万元)")
    private Long currentValue;

    /**
     * 资产状态 1:闲置 2:使用中 3:借用中 4:已报废
     */
    @ExcelProperty(value = "资产状态 1:闲置 2:使用中 3:借用中 4:已报废")
    private Long assetStatus;

    /**
     * 保管部门ID
     */
    @ExcelProperty(value = "保管部门ID")
    private Long custodyDeptId;

    /**
     * 保管部门名称
     */
    private String custodyDeptName;

    /**
     * 保管人ID
     */
    @ExcelProperty(value = "保管人ID")
    private Long custodianUserId;

    /**
     * 保管人名称
     */
    private String custodianUserName;

    /**
     * 报废操作人ID
     */
    @ExcelProperty(value = "报废操作人ID")
    private Long scrapOperatorUserId;

    /**
     * 报废操作人名称
     */
    private String scrapOperatorUserName;

    /**
     * 报废原因字典项ID
     */
    @ExcelProperty(value = "报废原因字典项ID")
    private Long scrapReasonId;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 报废说明
     */
    @ExcelProperty(value = "报废说明")
    private String scrapDesc;

    /**
     * 报废时间
     */
    @ExcelProperty(value = "报废时间")
    private Date scrapTime;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    private String remark;


}
