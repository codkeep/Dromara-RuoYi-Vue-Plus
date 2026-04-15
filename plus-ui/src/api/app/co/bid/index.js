import request from '@/utils/request';

/**
 * 查询投标主列表
 * @param query
 * @returns {*}
 */

export const listBid = (query) => {
  return request({
    url: '/co/bid/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询投标统计
 * @param query
 * @returns {*}
 */
export const getBidSummary = (query) => {
  return request({
    url: '/co/bid/summary',
    method: 'get',
    params: query
  });
};

/**
 * 查询投标主详细
 * @param id
 */
export const getBid = (id) => {
  return request({
    url: '/co/bid/' + id,
    method: 'get'
  });
};

/**
 * 新增投标主
 * @param data
 */
export const addBid = (data) => {
  return request({
    url: '/co/bid',
    method: 'post',
    data: data
  });
};

/**
 * 修改投标主
 * @param data
 */
export const updateBid = (data) => {
  return request({
    url: '/co/bid',
    method: 'put',
    data: data
  });
};

/**
 * 删除投标主
 * @param id
 */
export const delBid = (id) => {
  return request({
    url: '/co/bid/' + id,
    method: 'delete'
  });
};
