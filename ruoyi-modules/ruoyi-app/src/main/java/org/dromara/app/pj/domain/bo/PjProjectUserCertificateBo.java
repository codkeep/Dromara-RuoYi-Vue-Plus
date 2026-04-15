package org.dromara.app.pj.domain.bo;

import org.dromara.app.pj.domain.PjProjectUserCertificate;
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
 * 人员证书业务对象 pj_project_user_certificate
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = PjProjectUserCertificate.class, reverseConvertGenerate = false)
public class PjProjectUserCertificateBo extends BaseEntity {

    /**
     * 主键ID
     */
    @NotNull(message = "主键ID不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 项目用户ID
     */
    private Long projectUserId;

    /**
     * 证书名称
     */
    private String certificateName;

    /**
     * 证书类型字典项ID
     */
    private Long certificateTypeId;

    /**
     * 证书级别字典项ID
     */
    private Long certificateLevelId;

    /**
     * 证书编号
     */
    private String certificateNo;

    /**
     * 发证机关
     */
    private String issuingAuthority;

    /**
     * 证书有效期类型 1:有固定到期时间 2:长期有效
     */
    private Long validityType;

    /**
     * 有效期开始时间
     */
    private Date validStartDate;

    /**
     * 有效期结束时间
     */
    private Date validEndDate;

    /**
     * 项目使用限制 1:可多项目使用 2:仅限单项目使用
     */
    private Long projectUsageLimit;

    /**
     * 备注
     */
    private String remark;


}
