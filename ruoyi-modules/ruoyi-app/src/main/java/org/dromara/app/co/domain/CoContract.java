package org.dromara.app.co.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 公司合同对象 co_contract
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("co_contract")
public class CoContract extends TenantEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 合同类型 1:公司合同 2:分包合同
     */
    private Long contractCategory;

    /**
     * 合同名称
     */
    private String contractName;

    /**
     * 合同编号
     */
    private String contractCode;

    /**
     * 相关项目ID
     */
    private Long projectId;

    /**
     * 结算id
     */
    private Long settlementId;

    /**
     * 合同类别字典项ID
     */
    private Long contractTypeId;

    /**
     * 合同状态 1:草稿 2:生效 3:完成 4:终止
     */
    private Long contractStatus;

    /**
     * 合同总额(元)
     */
    private BigDecimal contractAmount;

    /**
     * 履约保证金(元)
     */
    private BigDecimal performanceBondAmount;

    /**
     * 尾款金额(元)
     */
    private BigDecimal tailAmount;

    /**
     * 尾款比例(%)
     */
    private BigDecimal tailRatio;

    /**
     * 业主单位ID
     */
    private Long ownerPartyId;

    /**
     * 业主联系人
     */
    private String ownerContactPerson;

    /**
     * 业主联系电话
     */
    private String ownerContactPhone;

    /**
     * 乙方单位ID
     */
    private Long partyBId;

    /**
     * 项目资质单位ID
     */
    private Long qualificationPartyId;

    /**
     * 项目负责人ID
     */
    private Long projectManagerId;

    /**
     * 签订日期
     */
    private Date signDate;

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
