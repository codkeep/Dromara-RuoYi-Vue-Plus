export interface MeetingAttendeeVO {
  /**
   * 主键ID
   */
  id: string | number;

  /**
   * 会议ID
   */
  meetingId: string | number;

  /**
   * 参会人员ID
   */
  userId: string | number;

  /**
   * 回复状态 1:待回复 2:已同意 3:已拒绝
   */
  replyStatus: number;

  /**
   * 回复时间
   */
  replyTime: string;

  /**
   * 拒绝原因
   */
  rejectReason: string;

  /**
   * 备注
   */
  remark: string;

}

export interface MeetingAttendeeForm extends BaseEntity {
  /**
   * 主键ID
   */
  id?: string | number;

  /**
   * 会议ID
   */
  meetingId?: string | number;

  /**
   * 参会人员ID
   */
  userId?: string | number;

  /**
   * 回复状态 1:待回复 2:已同意 3:已拒绝
   */
  replyStatus?: number;

  /**
   * 回复时间
   */
  replyTime?: string;

  /**
   * 拒绝原因
   */
  rejectReason?: string;

  /**
   * 备注
   */
  remark?: string;

}

export interface MeetingAttendeeQuery extends PageQuery {

  /**
   * 会议ID
   */
  meetingId?: string | number;

  /**
   * 参会人员ID
   */
  userId?: string | number;

  /**
   * 回复状态 1:待回复 2:已同意 3:已拒绝
   */
  replyStatus?: number;

  /**
   * 回复时间
   */
  replyTime?: string;

  /**
   * 拒绝原因
   */
  rejectReason?: string;

  /**
   * 日期范围参数
   */
  params?: any;
}
