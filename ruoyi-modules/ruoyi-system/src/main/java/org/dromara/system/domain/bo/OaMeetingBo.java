package org.dromara.system.domain.bo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.core.xss.Xss;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.system.domain.OaMeeting;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;
import java.util.List;

/**
 * 会议业务对象 oa_meeting
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = OaMeeting.class, reverseConvertGenerate = false)
public class OaMeetingBo extends BaseEntity {

    @NotNull(message = "会议ID不能为空", groups = {EditGroup.class})
    private Long id;

    /**
     * 会议主题
     */
    @Xss(message = "会议主题不能包含脚本字符")
    @NotBlank(message = "会议主题不能为空", groups = {AddGroup.class, EditGroup.class})
    @Size(max = 50, message = "会议主题不能超过50个字符")
    private String meetingSubject;

    /**
     * 会议简介
     */
    @Xss(message = "会议简介不能包含脚本字符")
    @Size(max = 1000, message = "会议简介不能超过1000个字符")
    private String meetingIntro;

    /**
     * 会议地点
     */
    @Xss(message = "会议地点不能包含脚本字符")
    @NotBlank(message = "会议地点不能为空", groups = {AddGroup.class, EditGroup.class})
    @Size(max = 255, message = "会议地点不能超过255个字符")
    private String meetingLocation;

    /**
     * 预计时长(分钟)
     */
    @NotNull(message = "预计时长不能为空", groups = {AddGroup.class, EditGroup.class})
    private Integer estimatedDurationMinutes;

    /**
     * 会议开始时间
     */
    @NotNull(message = "会议开始时间不能为空", groups = {AddGroup.class, EditGroup.class})
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date meetingStartTime;

    /**
     * 会前提醒(分钟)
     */
    @NotNull(message = "会前提醒不能为空", groups = {AddGroup.class, EditGroup.class})
    private Integer remindBeforeMinutes;

    /**
     * 会议组织者ID
     */
    private Long organizerUserId;

    /**
     * 会议状态
     */
    private Integer meetingStatus;

    /**
     * 备注
     */
    @Xss(message = "备注不能包含脚本字符")
    @Size(max = 1000, message = "备注不能超过1000个字符")
    private String remark;

    /**
     * 参会人员ID集合
     */
    @NotEmpty(message = "参会人员不能为空", groups = {AddGroup.class, EditGroup.class})
    private List<Long> attendeeUserIds;

}
