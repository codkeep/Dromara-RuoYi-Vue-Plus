import request from '@/utils/request';

/**
 * 查询还车登记列表
 * @param query
 * @returns {*}
 */

export const listReturnRecord = (query) => {
  return request({
    url: '/car/returnRecord/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询还车登记详细
 * @param id
 */
export const getReturnRecord = (id) => {
  return request({
    url: '/car/returnRecord/' + id,
    method: 'get'
  });
};

/**
 * 新增还车登记
 * @param data
 */
export const addReturnRecord = (data) => {
  return request({
    url: '/car/returnRecord',
    method: 'post',
    data: data
  });
};

/**
 * 修改还车登记
 * @param data
 */
export const updateReturnRecord = (data) => {
  return request({
    url: '/car/returnRecord',
    method: 'put',
    data: data
  });
};

/**
 * 删除还车登记
 * @param id
 */
export const delReturnRecord = (id) => {
  return request({
    url: '/car/returnRecord/' + id,
    method: 'delete'
  });
};
