package org.dromara.app.co.domain.bo;

import org.dromara.app.co.domain.CoRelatedParty;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 相关方信息业务对象 co_related_party
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = CoRelatedParty.class, reverseConvertGenerate = false)
public class CoRelatedPartyBo extends BaseEntity {

    /**
     * 主键ID
     */
    @NotNull(message = "主键ID不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 企业名称
     */
    @NotBlank(message = "企业名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String companyName;

    /**
     * 企业代码
     */
    @NotBlank(message = "企业代码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String companyCode;

    /**
     * 企业类型字典项ID
     */
    private Long companyTypeId;

    /**
     * 企业状态 1:正常 0:停用
     */
    private Long companyStatus;

    /**
     * 联系人
     */
    private String contactPerson;

    /**
     * 联系电话
     */
    private String contactPhone;

    /**
     * 电子邮箱
     */
    private String email;

    /**
     * 注册地址
     */
    private String registerAddress;

    /**
     * 业务范围
     */
    private String businessScope;

    /**
     * 备注
     */
    private String remark;


}
