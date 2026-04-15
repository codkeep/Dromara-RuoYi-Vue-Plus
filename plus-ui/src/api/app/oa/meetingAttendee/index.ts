import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { MeetingAttendeeVO, MeetingAttendeeForm, MeetingAttendeeQuery } from '@/api/oa/meetingAttendee/types';

/**
 * 查询会议参会人员列表
 * @param query
 * @returns {*}
 */

export const listMeetingAttendee = (query?: MeetingAttendeeQuery): AxiosPromise<MeetingAttendeeVO[]> => {
  return request({
    url: '/oa/meetingAttendee/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询会议参会人员详细
 * @param id
 */
export const getMeetingAttendee = (id: string | number): AxiosPromise<MeetingAttendeeVO> => {
  return request({
    url: '/oa/meetingAttendee/' + id,
    method: 'get'
  });
};

/**
 * 新增会议参会人员
 * @param data
 */
export const addMeetingAttendee = (data: MeetingAttendeeForm) => {
  return request({
    url: '/oa/meetingAttendee',
    method: 'post',
    data: data
  });
};

/**
 * 修改会议参会人员
 * @param data
 */
export const updateMeetingAttendee = (data: MeetingAttendeeForm) => {
  return request({
    url: '/oa/meetingAttendee',
    method: 'put',
    data: data
  });
};

/**
 * 删除会议参会人员
 * @param id
 */
export const delMeetingAttendee = (id: string | number | Array<string | number>) => {
  return request({
    url: '/oa/meetingAttendee/' + id,
    method: 'delete'
  });
};
