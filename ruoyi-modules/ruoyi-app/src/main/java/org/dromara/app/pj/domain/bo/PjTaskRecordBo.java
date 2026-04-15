package org.dromara.app.pj.domain.bo;

import org.dromara.app.pj.domain.PjTaskRecord;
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
 * 任务处理记录业务对象 pj_task_record
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = PjTaskRecord.class, reverseConvertGenerate = false)
public class PjTaskRecordBo extends BaseEntity {

    /**
     * 主键ID
     */
    @NotNull(message = "主键ID不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 任务ID
     */
    @NotNull(message = "任务ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long taskId;

    /**
     * 处理类型 1:执行 2:无需执行
     */
    @NotNull(message = "处理类型 1:执行 2:无需执行不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long handleType;

    /**
     * 处理人ID
     */
    private Long handleUserId;

    /**
     * 处理时间
     */
    @NotNull(message = "处理时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date handleTime;

    /**
     * 处理说明/无需执行原因
     */
    private String handleDesc;

    /**
     * 下次提醒时间
     */
    private Date nextRemindTime;

    /**
     * 是否结束循环 0:否 1:是
     */
    @NotNull(message = "是否结束循环 0:否 1:是不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long isCycleEnd;

    /**
     * 备注
     */
    private String remark;


}
