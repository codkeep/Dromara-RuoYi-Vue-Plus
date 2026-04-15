package org.dromara.app.co.domain.bo;

import org.dromara.app.co.domain.CoTender;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 招标主业务对象 co_tender
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = CoTender.class, reverseConvertGenerate = false)
public class CoTenderBo extends BaseEntity {

    /**
     * 主键ID
     */
    @NotNull(message = "主键ID不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 项目名称
     */
    @NotBlank(message = "项目名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String projectName;

    /**
     * 招标方式字典项ID
     */
    private Long tenderMethodId;

    /**
     * 附件数量
     */
    private Long attachmentCount;

    /**
     * 开标时间
     */
    private Date bidOpenTime;

    /**
     * 投标开始时间
     */
    private Date bidStartTime;

    /**
     * 投标结束时间
     */
    private Date bidEndTime;

    /**
     * 招标要求
     */
    private String tenderRequirement;

    /**
     * 中标供应商ID
     */
    private Long winningSupplierId;

    /**
     * 中标价格（元）
     */
    private BigDecimal winningPrice;

    /**
     * 备注
     */
    private String remark;

    /**
     * 招标状态（页面筛选辅助字段）
     */
    private String bidStatus;

    /**
     * 供应商列表
     */
    private List<CoTenderSupplierBo> supplierList;


}
