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
 * 会议主表对象 oa_meeting
 */
@Data
@TableName("oa_meeting")
public class OaMeeting implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @TableId(value = "id")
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
     * 会议状态 1:待开始 2:进行中 3:已结束 4:已取消
     */
    private Integer meetingStatus;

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
