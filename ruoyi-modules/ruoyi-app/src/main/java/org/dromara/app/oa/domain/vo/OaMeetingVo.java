package org.dromara.app.oa.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.app.oa.domain.OaMeeting;
import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.common.translation.annotation.Translation;
import org.dromara.common.translation.constant.TransConstant;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;
import java.util.List;



/**
 * 会议预约视图对象 oa_meeting
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = OaMeeting.class)
public class OaMeetingVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @ExcelProperty(value = "主键ID")
    private Long id;

    /**
     * 会议主题
     */
    @ExcelProperty(value = "会议主题")
    private String meetingSubject;

    /**
     * 会议简介
     */
    @ExcelProperty(value = "会议简介")
    private String meetingIntro;

    /**
     * 会议地点
     */
    @ExcelProperty(value = "会议地点")
    private String meetingLocation;

    /**
     * 预计时长(分钟)
     */
    @ExcelProperty(value = "预计时长(分钟)")
    private Long estimatedDurationMinutes;

    /**
     * 会议开始时间
     */
    @ExcelProperty(value = "会议开始时间")
    private Date meetingStartTime;

    /**
     * 会前提醒，单位分钟
     */
    @ExcelProperty(value = "会前提醒，单位分钟")
    private Long remindBeforeMinutes;

    /**
     * 会议组织者ID
     */
    @ExcelProperty(value = "会议组织者ID")
    private Long organizerUserId;

    /**
     * 会议组织者
     */
    @Translation(type = TransConstant.USER_ID_TO_NICKNAME, mapper = "organizerUserId")
    private String organizerUserName;

    /**
     * 会议状态 1:待开始 2:进行中 3:已结束 4:已取消
     */
    @ExcelProperty(value = "会议状态 1:待开始 2:进行中 3:已结束 4:已取消")
    private Long meetingStatus;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    private String remark;

    /**
     * 参会人员ID列表
     */
    private List<Long> attendeeUserIds;

    /**
     * 参会人数
     */
    private Long attendeeCount;

    /**
     * 已回复人数
     */
    private Long repliedCount;

    /**
     * 待回复人数
     */
    private Long pendingCount;


}
