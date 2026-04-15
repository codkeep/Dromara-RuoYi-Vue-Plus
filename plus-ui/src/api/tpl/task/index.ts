import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { TaskVO, TaskForm, TaskQuery } from '@/api/tpl/task/types';

/**
 * 查询模板任务列表
 * @param query
 * @returns {*}
 */

export const listTask = (query?: TaskQuery): AxiosPromise<TaskVO[]> => {
  return request({
    url: '/tpl/task/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询模板任务详细
 * @param id
 */
export const getTask = (id: string | number): AxiosPromise<TaskVO> => {
  return request({
    url: '/tpl/task/' + id,
    method: 'get'
  });
};

/**
 * 新增模板任务
 * @param data
 */
export const addTask = (data: TaskForm) => {
  return request({
    url: '/tpl/task',
    method: 'post',
    data: data
  });
};

/**
 * 修改模板任务
 * @param data
 */
export const updateTask = (data: TaskForm) => {
  return request({
    url: '/tpl/task',
    method: 'put',
    data: data
  });
};

/**
 * 删除模板任务
 * @param id
 */
export const delTask = (id: string | number | Array<string | number>) => {
  return request({
    url: '/tpl/task/' + id,
    method: 'delete'
  });
};
