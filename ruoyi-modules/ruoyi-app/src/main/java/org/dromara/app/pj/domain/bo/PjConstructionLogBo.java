package org.dromara.app.pj.domain.bo;

import org.dromara.app.pj.domain.PjConstructionLog;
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
 * 施工日志业务对象 pj_construction_log
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = PjConstructionLog.class, reverseConvertGenerate = false)
public class PjConstructionLogBo extends BaseEntity {

    /**
     * 主键ID
     */
    @NotNull(message = "主键ID不能为空", groups = { EditGroup.class })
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


}
