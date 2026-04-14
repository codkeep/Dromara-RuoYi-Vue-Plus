package org.dromara.system.domain.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.common.translation.annotation.Translation;
import org.dromara.common.translation.constant.TransConstant;
import org.dromara.system.domain.OaMeetingAttendee;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;

/**
 * 会议参会人员视图对象 oa_meeting_attendee
 */
@Data
@AutoMapper(target = OaMeetingAttendee.class)
public class OaMeetingAttendeeVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private Long id;

    /**
     * 会议ID
     */
    private Long meetingId;

    /**
     * 参会人员ID
     */
    private Long userId;

    /**
     * 参会人员名称
     */
    @Translation(type = TransConstant.USER_ID_TO_NAME, mapper = "userId")
    private String userName;

    /**
     * 回复状态 1:待回复 2:已同意 3:已拒绝
     */
    private Integer replyStatus;

    /**
     * 回复时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date replyTime;

    /**
     * 拒绝原因
     */
    private String rejectReason;

}
