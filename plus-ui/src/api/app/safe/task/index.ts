import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { TaskVO, TaskForm, TaskQuery } from '@/api/safe/task/types';

/**
 * 查询安全任务主列表
 * @param query
 * @returns {*}
 */

export const listTask = (query?: TaskQuery): AxiosPromise<TaskVO[]> => {
  return request({
    url: '/safe/task/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询安全任务主详细
 * @param id
 */
export const getTask = (id: string | number): AxiosPromise<TaskVO> => {
  return request({
    url: '/safe/task/' + id,
    method: 'get'
  });
};

/**
 * 新增安全任务主
 * @param data
 */
export const addTask = (data: TaskForm) => {
  return request({
    url: '/safe/task',
    method: 'post',
    data: data
  });
};

/**
 * 修改安全任务主
 * @param data
 */
export const updateTask = (data: TaskForm) => {
  return request({
    url: '/safe/task',
    method: 'put',
    data: data
  });
};

/**
 * 删除安全任务主
 * @param id
 */
export const delTask = (id: string | number | Array<string | number>) => {
  return request({
    url: '/safe/task/' + id,
    method: 'delete'
  });
};
