package org.dromara.app.oa.domain;

import org.dromara.common.mybatis.core.domain.BaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 会议参会人员对象 oa_meeting_attendee
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("oa_meeting_attendee")
public class OaMeetingAttendee extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id")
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

    /**
     * 状态 1:正常 0:删除
     */
    @TableLogic
    private Long delFlag;

    /**
     * 版本号
     */
    @Version
    private Long version;


}
