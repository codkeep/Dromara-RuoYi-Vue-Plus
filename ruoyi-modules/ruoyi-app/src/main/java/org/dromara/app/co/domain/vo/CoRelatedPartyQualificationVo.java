package org.dromara.app.co.domain.vo;

import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.app.co.domain.CoRelatedPartyQualification;
import org.dromara.common.translation.annotation.Translation;
import org.dromara.common.translation.constant.TransConstant;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;

/**
 * 相关方资质证书视图对象
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = CoRelatedPartyQualification.class)
public class CoRelatedPartyQualificationVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @ExcelProperty("主键")
    private Long id;

    private Long relatedPartyId;

    @ExcelProperty("资质名称")
    private String qualificationName;

    @ExcelProperty("证书编号")
    private String certificateNumber;

    private Long qualificationTypeId;

    @Translation(type = TransConstant.DICT_TYPE_TO_LABEL, mapper = "qualificationTypeId", other = "co_related_party_qualification_type")
    private String qualificationTypeName;

    @ExcelProperty("颁发机构")
    private String issuingAuthority;

    private Date issueDate;

    private Date validStartDate;

    private Integer validityMode;

    private Date expiryDate;

    private Long certificateStatusId;

    @Translation(type = TransConstant.DICT_TYPE_TO_LABEL, mapper = "certificateStatusId", other = "co_related_party_qual_certificate_status")
    private String certificateStatusName;

    private String attachmentOssId;

    private String remark;
}
