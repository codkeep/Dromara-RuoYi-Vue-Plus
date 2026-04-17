package org.dromara.app.oa.domain.bo;

import org.dromara.app.oa.domain.OaMeeting;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import java.util.List;

/**
 * 会议预约业务对象 oa_meeting
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = OaMeeting.class, reverseConvertGenerate = false)
public class OaMeetingBo extends BaseEntity {

    /**
     * 主键ID
     */
    @NotNull(message = "主键ID不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 会议主题
     */
    @NotBlank(message = "会议主题不能为空", groups = { AddGroup.class, EditGroup.class })
    private String meetingSubject;

    /**
     * 会议简介
     */
    private String meetingIntro;

    /**
     * 会议地点
     */
    private String meetingLocation;

    /**
     * 预计时长(分钟)
     */
    private Long estimatedDurationMinutes;

    /**
     * 会议开始时间
     */
    private Date meetingStartTime;

    /**
     * 会前提醒，单位分钟
     */
    private Long remindBeforeMinutes;

    /**
     * 会议组织者ID
     */
    private Long organizerUserId;

    /**
     * 会议状态 1:待开始 2:进行中 3:已结束 4:已取消
     */
    private Long meetingStatus;

    /**
     * 备注
     */
    private String remark;

    /**
     * 参会人员ID列表
     */
    private List<Long> attendeeUserIds;


}
