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
     * 企业类型（字典 dict_value：1合作伙伴 2服务商 3供应商）
     */
    @NotNull(message = "企业类型不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long companyTypeId;

    /**
     * 企业状态（字典 dict_value：1正常 2暂停合作 3黑名单）
     */
    @NotNull(message = "企业状态不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long companyStatus;

    /**
     * 联系人
     */
    @NotBlank(message = "联系人不能为空", groups = { AddGroup.class, EditGroup.class })
    private String contactPerson;

    /**
     * 联系电话（11位手机号）
     */
    @NotBlank(message = "联系电话不能为空", groups = { AddGroup.class, EditGroup.class })
    @Pattern(
        regexp = "^1[3-9]\\d{9}$",
        message = "联系电话格式不正确，请输入11位手机号",
        groups = { AddGroup.class, EditGroup.class }
    )
    private String contactPhone;

    /**
     * 电子邮箱（选填，填写时须为合法邮箱格式）
     */
    @Email(message = "电子邮箱格式不正确", groups = { AddGroup.class, EditGroup.class })
    @Size(max = 100, message = "电子邮箱长度不能超过{max}个字符", groups = { AddGroup.class, EditGroup.class })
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

    /**
     * 关键字（企业名称或联系人模糊查询）
     */
    private String keyword;

}
