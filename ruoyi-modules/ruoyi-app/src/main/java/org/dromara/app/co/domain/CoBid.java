package org.dromara.app.co.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;
import java.math.BigDecimal;

/**
 * 投标主对象 co_bid
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("co_bid")
public class CoBid extends TenantEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 项目名称
     */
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
    private BigDecimal bidBondAmount;

    /**
     * 保证金形式字典项ID
     */
    private Long bidBondFormId;

    /**
     * 保证金状态字典项ID
     */
    private Long bidBondStatusId;

    /**
     * 附件OSS ID串
     */
    private String attachmentOssIds;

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
