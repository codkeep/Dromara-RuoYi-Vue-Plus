package org.dromara.app.co.domain.bo;

import org.dromara.app.co.domain.CoBid;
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
 * 投标主业务对象 co_bid
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = CoBid.class, reverseConvertGenerate = false)
public class CoBidBo extends BaseEntity {

    /**
     * 主键ID
     */
    @NotNull(message = "主键ID不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 项目名称
     */
    @NotBlank(message = "项目名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String projectName;

    /**
     * 项目编号
     */
    private String projectCode;

    /**
     * 招标单位
     */
    private String tenderUnit;

    /**
     * 招标单位联系人
     */
    private String tenderUnitContactPerson;

    /**
     * 招标单位联系电话
     */
    private String tenderUnitContactPhone;

    /**
     * 招标代理机构
     */
    private String tenderAgency;

    /**
     * 招标代理联系人
     */
    private String tenderAgencyContactPerson;

    /**
     * 招标代理电话
     */
    private String tenderAgencyPhone;

    /**
     * 项目负责人ID
     */
    private Long projectManagerId;

    /**
     * 项目描述
     */
    private String projectDesc;

    /**
     * 报名截止时间
     */
    private Date registrationDeadline;

    /**
     * 开标日期
     */
    private Date bidOpenTime;

    /**
     * 报价情况
     */
    private String quoteInfo;

    /**
     * 投标状态字典项ID
     */
    private Long bidStatusId;

    /**
     * 保证金金额
     */
    private Long bidBondAmount;

    /**
     * 保证金形式字典项ID
     */
    private Long bidBondFormId;

    /**
     * 保证金状态字典项ID
     */
    private Long bidBondStatusId;

    /**
     * 备注
     */
    private String remark;


}
