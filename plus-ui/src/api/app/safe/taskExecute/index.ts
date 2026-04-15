import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { TaskExecuteVO, TaskExecuteForm, TaskExecuteQuery } from '@/api/safe/taskExecute/types';

/**
 * 查询安全任务执行记录列表
 * @param query
 * @returns {*}
 */

export const listTaskExecute = (query?: TaskExecuteQuery): AxiosPromise<TaskExecuteVO[]> => {
  return request({
    url: '/safe/taskExecute/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询安全任务执行记录详细
 * @param id
 */
export const getTaskExecute = (id: string | number): AxiosPromise<TaskExecuteVO> => {
  return request({
    url: '/safe/taskExecute/' + id,
    method: 'get'
  });
};

/**
 * 新增安全任务执行记录
 * @param data
 */
export const addTaskExecute = (data: TaskExecuteForm) => {
  return request({
    url: '/safe/taskExecute',
    method: 'post',
    data: data
  });
};

/**
 * 修改安全任务执行记录
 * @param data
 */
export const updateTaskExecute = (data: TaskExecuteForm) => {
  return request({
    url: '/safe/taskExecute',
    method: 'put',
    data: data
  });
};

/**
 * 删除安全任务执行记录
 * @param id
 */
export const delTaskExecute = (id: string | number | Array<string | number>) => {
  return request({
    url: '/safe/taskExecute/' + id,
    method: 'delete'
  });
};
