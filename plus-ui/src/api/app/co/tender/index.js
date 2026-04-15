import request from '@/utils/request';

/**
 * 查询招标主列表
 * @param query
 * @returns {*}
 */

export const listTender = (query) => {
  return request({
    url: '/co/tender/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询招标主详细
 * @param id
 */
export const getTender = (id) => {
  return request({
    url: '/co/tender/' + id,
    method: 'get'
  });
};

/**
 * 新增招标主
 * @param data
 */
export const addTender = (data) => {
  return request({
    url: '/co/tender',
    method: 'post',
    data: data
  });
};

/**
 * 修改招标主
 * @param data
 */
export const updateTender = (data) => {
  return request({
    url: '/co/tender',
    method: 'put',
    data: data
  });
};

/**
 * 删除招标主
 * @param id
 */
export const delTender = (id) => {
  return request({
    url: '/co/tender/' + id,
    method: 'delete'
  });
};
