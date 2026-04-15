package org.dromara.app.pj.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 人员证书对象 pj_project_user_certificate
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("pj_project_user_certificate")
public class PjProjectUserCertificate extends TenantEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id")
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
