package org.dromara.app.co.domain.bo;

import org.dromara.app.co.domain.CoContract;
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
 * 公司合同业务对象 co_contract
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = CoContract.class, reverseConvertGenerate = false)
public class CoContractBo extends BaseEntity {

    /**
     * 主键ID
     */
    @NotNull(message = "主键ID不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 合同类型 1:公司合同 2:分包合同
     */
    @NotNull(message = "合同类型 1:公司合同 2:分包合同不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long contractCategory;

    /**
     * 合同名称
     */
    @NotBlank(message = "合同名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String contractName;

    /**
     * 合同编号
     */
    @NotBlank(message = "合同编号不能为空", groups = { AddGroup.class, EditGroup.class })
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
     * 合同总额(元)
     */
    private Long contractAmount;

    /**
     * 履约保证金(元)
     */
    private Long performanceBondAmount;

    /**
     * 尾款金额(元)
     */
    private Long tailAmount;

    /**
     * 尾款比例(%)
     */
    private Long tailRatio;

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


}
