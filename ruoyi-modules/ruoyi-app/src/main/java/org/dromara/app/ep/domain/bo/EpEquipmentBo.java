package org.dromara.app.ep.domain.bo;

import org.dromara.app.ep.domain.EpEquipment;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * 资产主业务对象 ep_equipment
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = EpEquipment.class, reverseConvertGenerate = false)
public class EpEquipmentBo extends BaseEntity {

    /**
     * 主键ID
     */
    @NotNull(message = "主键ID不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 资产编号
     */
    private String assetCode;

    /**
     * 资产名称
     */
    @NotBlank(message = "资产名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String assetName;

    /**
     * 资产类别字典项ID
     */
    private Long assetCategoryId;

    /**
     * 规格型号
     */
    @NotBlank(message = "规格型号不能为空", groups = { AddGroup.class, EditGroup.class })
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
    @NotNull(message = "资产状态 1:闲置 2:使用中 3:借用中 4:已报废不能为空", groups = { AddGroup.class, EditGroup.class })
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


}
