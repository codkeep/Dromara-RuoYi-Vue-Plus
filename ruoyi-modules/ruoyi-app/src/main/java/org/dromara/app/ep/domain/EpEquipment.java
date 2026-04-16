package org.dromara.app.ep.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 资产主对象 ep_equipment
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("ep_equipment")
public class EpEquipment extends TenantEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 资产编号
     */
    private String assetCode;

    /**
     * 资产名称
     */
    private String assetName;

    /**
     * 资产类别字典项ID
     */
    private Long assetCategoryId;

    /**
     * 规格型号
     */
    private String specModel;

    /**
     * 购买日期
     */
    private Date purchaseDate;

    /**
     * 购入金额(万元)
     */
    private Long purchaseAmount;

    /**
     * 原值(万元)
     */
    private Long originalValue;

    /**
     * 现值(万元)
     */
    private Long currentValue;

    /**
     * 资产状态 1:闲置 2:使用中 3:借用中 4:已报废
     */
    private Long assetStatus;

    /**
     * 保管部门ID
     */
    private Long custodyDeptId;

    /**
     * 保管人ID
     */
    private Long custodianUserId;

    /**
     * 报废操作人ID
     */
    private Long scrapOperatorUserId;

    /**
     * 报废原因字典项ID
     */
    private Long scrapReasonId;

    /**
     * 报废说明
     */
    private String scrapDesc;

    /**
     * 报废时间
     */
    private Date scrapTime;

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
