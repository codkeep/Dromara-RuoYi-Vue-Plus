package org.dromara.app.oa.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.app.oa.domain.OaMeetingAttendee;
import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;



/**
 * 会议参会人员视图对象 oa_meeting_attendee
 *
 * @author Lion Li
 * @date 2026-04-15
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = OaMeetingAttendee.class)
public class OaMeetingAttendeeVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @ExcelProperty(value = "主键ID")
    private Long id;

    /**
     * 会议ID
     */
    @ExcelProperty(value = "会议ID")
    private Long meetingId;

    /**
     * 参会人员ID
     */
    @ExcelProperty(value = "参会人员ID")
    private Long userId;

    /**
     * 回复状态 1:待回复 2:已同意 3:已拒绝
     */
    @ExcelProperty(value = "回复状态 1:待回复 2:已同意 3:已拒绝")
    private Long replyStatus;

    /**
     * 回复时间
     */
    @ExcelProperty(value = "回复时间")
    private Date replyTime;

    /**
     * 拒绝原因
     */
    @ExcelProperty(value = "拒绝原因")
    private String rejectReason;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    private String remark;


}
