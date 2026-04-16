package org.dromara.app.co.domain.bo;

import org.dromara.app.co.domain.CoTenderSupplier;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

import java.util.List;

/**
 * 招标供应商业务对象 co_tender_supplier
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = CoTenderSupplier.class, reverseConvertGenerate = false)
public class CoTenderSupplierBo extends BaseEntity {

    /**
     * 主键ID
     */
    @NotNull(message = "主键ID不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 招标ID
     */
    @NotNull(message = "招标ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long tenderId;

    /**
     * 供应商名称
     */
    @NotBlank(message = "供应商名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String supplierName;

    /**
     * 联系人
     */
    private String contactPerson;

    /**
     * 联系电话
     */
    private String contactPhone;

    /**
     * 公司地址
     */
    private String companyAddress;

    /**
     * 报价情况
     */
    private String quoteInfo;

    /**
     * 备注
     */
    private String remark;

    /**
     * 是否为中标供应商（页面辅助字段）
     */
    private Boolean winningSupplier;

    /**
     * 资质文件（页面辅助字段）
     */
    private List<String> qualificationFiles;

    /**
     * 资质文件ID（页面辅助字段）
     */
    private List<String> qualificationFileIds;

    /**
     * 投标文件（页面辅助字段）
     */
    private List<String> bidFiles;

    /**
     * 投标文件ID（页面辅助字段）
     */
    private List<String> bidFileIds;


}
