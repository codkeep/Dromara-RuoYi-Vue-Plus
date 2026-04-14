package org.dromara.system.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.Version;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;

/**
 * 会议参会人员对象 oa_meeting_attendee
 */
@Data
@TableName("oa_meeting_attendee")
public class OaMeetingAttendee implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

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
    private Integer replyStatus;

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
    @TableLogic(value = "1", delval = "0")
    private Integer state;

    /**
     * 版本号
     */
    @Version
    private Long version;

    /**
     * 创建用户ID
     */
    private Long createUser;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 更新用户ID
     */
    private Long updateUser;

    /**
     * 更新时间
     */
    private Date updateTime;

}
