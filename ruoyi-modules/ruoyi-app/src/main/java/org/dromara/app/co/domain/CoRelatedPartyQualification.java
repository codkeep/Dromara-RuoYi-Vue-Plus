package org.dromara.app.co.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.Version;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.common.tenant.core.TenantEntity;

import java.io.Serial;
import java.util.Date;

/**
 * 相关方资质证书对象 co_related_party_qualification
 *
 * @author Lion Li
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("co_related_party_qualification")
public class CoRelatedPartyQualification extends TenantEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    @TableId(value = "id")
    private Long id;

    /** 相关方ID */
    private Long relatedPartyId;

    /** 资质名称 */
    private String qualificationName;

    /** 证书编号 */
    private String certificateNumber;

    /** 资质类型（字典 dict_value） */
    private Long qualificationTypeId;

    /** 颁发机构 */
    private String issuingAuthority;

    /** 颁发日期 */
    private Date issueDate;

    /** 有效期开始 */
    private Date validStartDate;

    /** 1时间有效 2长期有效 */
    private Integer validityMode;

    /** 有效期至 */
    private Date expiryDate;

    /** 证书状态（字典 dict_value） */
    private Long certificateStatusId;

    /** 附件 OSS ID 或路径 */
    private String attachmentOssId;

    /** 备注 */
    private String remark;

    @Version
    private Long version;

    /**
     * 删除标志（0代表存在 1代表删除）
     */
    @TableLogic
    private String delFlag;

}
