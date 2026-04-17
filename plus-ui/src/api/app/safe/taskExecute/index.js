import request from '@/utils/request';

/**
 * 查询安全任务执行记录列表
 * @param query
 * @returns {*}
 */

export const listTaskExecute = (query) => {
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
export const getTaskExecute = (id) => {
  return request({
    url: '/safe/taskExecute/' + id,
    method: 'get'
  });
};

/**
 * 查询安全任务执行记录历史列表
 * @param query
 * @returns {*}
 */
export const listTaskExecuteHistory = (query) => {
  return request({
    url: '/safe/taskExecute/history/list',
    method: 'get',
    params: query
  });
};

/**
 * 新增安全任务执行记录
 * @param data
 */
export const addTaskExecute = (data) => {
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
export const updateTaskExecute = (data) => {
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
export const delTaskExecute = (id) => {
  return request({
    url: '/safe/taskExecute/' + id,
    method: 'delete'
  });
};
