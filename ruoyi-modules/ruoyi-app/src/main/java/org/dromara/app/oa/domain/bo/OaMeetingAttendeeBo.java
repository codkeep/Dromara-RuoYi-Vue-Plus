package org.dromara.app.oa.domain.bo;

import org.dromara.app.oa.domain.OaMeetingAttendee;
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
 * 会议参会人员业务对象 oa_meeting_attendee
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = OaMeetingAttendee.class, reverseConvertGenerate = false)
public class OaMeetingAttendeeBo extends BaseEntity {

    /**
     * 主键ID
     */
    @NotNull(message = "主键ID不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 会议ID
     */
    @NotNull(message = "会议ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long meetingId;

    /**
     * 参会人员ID
     */
    @NotNull(message = "参会人员ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long userId;

    /**
     * 回复状态 1:待回复 2:已同意 3:已拒绝
     */
    private Long replyStatus;

    /**
     * 回复时间
     */
    private Date replyTime;

    /**
     * 拒绝原因
     */
    private String rejectReason;

    /**
     * 备注
     */
    private String remark;


}
