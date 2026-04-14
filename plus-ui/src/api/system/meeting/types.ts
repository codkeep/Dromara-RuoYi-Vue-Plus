export interface MeetingAttendeeVO {
  id: number;
  meetingId: number;
  userId: number;
  userName: string;
  replyStatus: number;
  replyTime: string;
  rejectReason: string;
}

export interface MeetingVO {
  id: number;
  meetingSubject: string;
  meetingIntro: string;
  meetingLocation: string;
  estimatedDurationMinutes: number;
  meetingStartTime: string;
  remindBeforeMinutes: number;
  organizerUserId: number;
  organizerUserName: string;
  meetingStatus: number;
  remark: string;
  createTime: string;
  attendeeCount: number;
  pendingCount: number;
  agreedCount: number;
  rejectedCount: number;
  attendeeUserIds: number[];
  attendees: MeetingAttendeeVO[];
}

export interface MeetingQuery extends PageQuery {
  meetingSubject: string;
}

export interface MeetingForm {
  id?: number;
  meetingSubject: string;
  meetingIntro: string;
  meetingLocation: string;
  estimatedDurationMinutes: number;
  meetingStartTime: string;
  remindBeforeMinutes: number;
  organizerUserId?: number;
  organizerUserName?: string;
  meetingStatus?: number;
  remark: string;
  attendeeUserIds: number[];
}
