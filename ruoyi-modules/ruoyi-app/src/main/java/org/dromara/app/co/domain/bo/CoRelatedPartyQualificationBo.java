package org.dromara.app.co.domain.bo;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.mybatis.core.domain.BaseEntity;

import java.util.Date;

/**
 * 相关方资质证书业务对象
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class CoRelatedPartyQualificationBo extends BaseEntity {

    @NotNull(message = "主键不能为空", groups = {EditGroup.class})
    private Long id;

    @NotNull(message = "相关方不能为空", groups = {AddGroup.class, EditGroup.class})
    private Long relatedPartyId;

    @NotBlank(message = "资质名称不能为空", groups = {AddGroup.class, EditGroup.class})
    @Size(max = 200, message = "资质名称长度不能超过{max}个字符", groups = {AddGroup.class, EditGroup.class})
    private String qualificationName;

    @NotBlank(message = "证书编号不能为空", groups = {AddGroup.class, EditGroup.class})
    @Size(max = 100, message = "证书编号长度不能超过{max}个字符", groups = {AddGroup.class, EditGroup.class})
    private String certificateNumber;

    @NotNull(message = "资质类型不能为空", groups = {AddGroup.class, EditGroup.class})
    private Long qualificationTypeId;

    @NotBlank(message = "颁发机构不能为空", groups = {AddGroup.class, EditGroup.class})
    @Size(max = 200, message = "颁发机构长度不能超过{max}个字符", groups = {AddGroup.class, EditGroup.class})
    private String issuingAuthority;

    @NotNull(message = "颁发日期不能为空", groups = {AddGroup.class, EditGroup.class})
    private Date issueDate;

    private Date validStartDate;

    @NotNull(message = "有效期方式不能为空", groups = {AddGroup.class, EditGroup.class})
    private Integer validityMode;

    private Date expiryDate;

    private Long certificateStatusId;

    @Size(max = 500, message = "附件长度不能超过{max}个字符", groups = {AddGroup.class, EditGroup.class})
    private String attachmentOssId;

    @Size(max = 1000, message = "备注长度不能超过{max}个字符", groups = {AddGroup.class, EditGroup.class})
    private String remark;
}
