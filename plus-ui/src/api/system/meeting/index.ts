import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { MeetingForm, MeetingQuery, MeetingVO } from './types';

// 查询会议列表
export function listMeeting(query: MeetingQuery): AxiosPromise<MeetingVO[]> {
  return request({
    url: '/system/meeting/list',
    method: 'get',
    params: query
  });
}

// 查询会议详情
export function getMeeting(id: string | number): AxiosPromise<MeetingVO> {
  return request({
    url: '/system/meeting/' + id,
    method: 'get'
  });
}

// 新增会议
export function addMeeting(data: MeetingForm) {
  return request({
    url: '/system/meeting',
    method: 'post',
    data
  });
}

// 修改会议
export function updateMeeting(data: MeetingForm) {
  return request({
    url: '/system/meeting',
    method: 'put',
    data
  });
}

// 删除会议
export function delMeeting(id: string | number | Array<string | number>) {
  return request({
    url: '/system/meeting/' + id,
    method: 'delete'
  });
}
