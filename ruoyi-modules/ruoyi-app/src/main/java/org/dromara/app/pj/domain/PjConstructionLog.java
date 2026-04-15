package org.dromara.app.pj.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 施工日志对象 pj_construction_log
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("pj_construction_log")
public class PjConstructionLog extends TenantEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 项目ID
     */
    private Long projectId;

    /**
     * 日期
     */
    private Date logDate;

    /**
     * 天气字典项ID
     */
    private Long weatherId;

    /**
     * 工作内容
     */
    private String workContent;

    /**
     * 投入人力
     */
    private Long laborInputCount;

    /**
     * 设备情况
     */
    private String equipmentUsage;

    /**
     * 进度情况
     */
    private String progressStatus;

    /**
     * 填报人ID
     */
    private Long reportUserId;

    /**
     * 质量情况
     */
    private String qualityStatus;

    /**
     * 安全情况
     */
    private String safetyStatus;

    /**
     * 问题记录
     */
    private String issueRecord;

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
