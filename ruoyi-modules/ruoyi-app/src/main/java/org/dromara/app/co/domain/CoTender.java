package org.dromara.app.co.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 招标主对象 co_tender
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("co_tender")
public class CoTender extends TenantEntity {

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
     * 招标方式字典项ID
     */
    private Long tenderMethodId;

    /**
     * 附件数量
     */
    private Long attachmentCount;

    /**
     * 开标时间
     */
    private Date bidOpenTime;

    /**
     * 投标开始时间
     */
    private Date bidStartTime;

    /**
     * 投标结束时间
     */
    private Date bidEndTime;

    /**
     * 招标要求
     */
    private String tenderRequirement;

    /**
     * 中标供应商ID
     */
    private Long winningSupplierId;

    /**
     * 中标价格（元）
     */
    private Long winningPrice;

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
