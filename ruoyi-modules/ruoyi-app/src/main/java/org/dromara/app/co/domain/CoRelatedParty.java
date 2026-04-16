package org.dromara.app.co.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 相关方信息对象 co_related_party
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("co_related_party")
public class CoRelatedParty extends TenantEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 企业名称
     */
    private String companyName;

    /**
     * 企业代码
     */
    private String companyCode;

    /**
     * 企业类型（存字典 dict_value：1合作伙伴 2服务商 3供应商）
     */
    private Long companyTypeId;

    /**
     * 企业状态（存字典 dict_value：1正常 2暂停合作 3黑名单）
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
