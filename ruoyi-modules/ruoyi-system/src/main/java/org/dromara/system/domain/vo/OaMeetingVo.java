package org.dromara.system.domain.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.common.translation.annotation.Translation;
import org.dromara.common.translation.constant.TransConstant;
import org.dromara.system.domain.OaMeeting;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * 会议视图对象 oa_meeting
 */
@Data
@AutoMapper(target = OaMeeting.class)
public class OaMeetingVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private Long id;

    /**
     * 会议主题
     */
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
    private Integer estimatedDurationMinutes;

    /**
     * 会议开始时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date meetingStartTime;

    /**
     * 会前提醒(分钟)
     */
    private Integer remindBeforeMinutes;

    /**
     * 会议组织者ID
     */
    private Long organizerUserId;

    /**
     * 会议组织者名称
     */
    @Translation(type = TransConstant.USER_ID_TO_NAME, mapper = "organizerUserId")
    private String organizerUserName;

    /**
     * 会议状态 1:待开始 2:进行中 3:已结束 4:已取消
     */
    private Integer meetingStatus;

    /**
     * 备注
     */
    private String remark;

    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    /**
     * 参会总人数
     */
    private Integer attendeeCount;

    /**
     * 待回复人数
     */
    private Integer pendingCount;

    /**
     * 同意人数
     */
    private Integer agreedCount;

    /**
     * 拒绝人数
     */
    private Integer rejectedCount;

    /**
     * 参会人员ID集合
     */
    private List<Long> attendeeUserIds;

    /**
     * 参会人员列表
     */
    private List<OaMeetingAttendeeVo> attendees;

}
