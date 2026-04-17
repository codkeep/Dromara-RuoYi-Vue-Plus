import request from '@/utils/request';

/**
 * 查询安全任务主列表
 * @param query
 * @returns {*}
 */

export const listTask = (query) => {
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
export const getTask = (id) => {
  return request({
    url: '/safe/task/' + id,
    method: 'get'
  });
};

/**
 * 查询安全任务主历史详细
 * @param id
 */
export const getTaskHistory = (id) => {
  return request({
    url: '/safe/task/history/' + id,
    method: 'get'
  });
};

/**
 * 查询安全任务主历史列表
 * @param query
 * @returns {*}
 */
export const listTaskHistory = (query) => {
  return request({
    url: '/safe/task/history/list',
    method: 'get',
    params: query
  });
};

/**
 * 新增安全任务主
 * @param data
 */
export const addTask = (data) => {
  return request({
    url: '/safe/task',
    method: 'post',
    data: data
  });
};

/**
 * 归档安全任务
 * @param data
 */
export const archiveTask = (data) => {
  return request({
    url: '/safe/task/archive',
    method: 'post',
    data
  });
};

/**
 * 修改安全任务主
 * @param data
 */
export const updateTask = (data) => {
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
export const delTask = (id) => {
  return request({
    url: '/safe/task/' + id,
    method: 'delete'
  });
};
