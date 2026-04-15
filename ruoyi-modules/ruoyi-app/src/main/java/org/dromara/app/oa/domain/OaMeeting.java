package org.dromara.app.oa.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 会议预约对象 oa_meeting
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("oa_meeting")
public class OaMeeting extends TenantEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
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
     * 版本号
     */
    @Version
    private Long version;

    /**
     * 删除标志（0代表存在 1代表删除）
     */
    @TableLogic
    private String delFlag;


}
