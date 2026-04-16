import request from '@/utils/request';

/**
 * 查询出车申请列表
 * @param query
 * @returns {*}
 */

export const listUseApply = (query) => {
  return request({
    url: '/car/useApply/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询出车申请详细
 * @param id
 */
export const getUseApply = (id) => {
  return request({
    url: '/car/useApply/' + id,
    method: 'get'
  });
};

/**
 * 新增出车申请
 * @param data
 */
export const addUseApply = (data) => {
  return request({
    url: '/car/useApply',
    method: 'post',
    data: data
  });
};

/**
 * 修改出车申请
 * @param data
 */
export const updateUseApply = (data) => {
  return request({
    url: '/car/useApply',
    method: 'put',
    data: data
  });
};

/**
 * 删除出车申请
 * @param id
 */
export const delUseApply = (id) => {
  return request({
    url: '/car/useApply/' + id,
    method: 'delete'
  });
};
