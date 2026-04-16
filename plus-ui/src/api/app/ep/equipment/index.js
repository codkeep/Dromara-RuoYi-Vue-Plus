import request from '@/utils/request';

/**
 * 查询资产主列表
 * @param query
 * @returns {*}
 */

export const listEquipment = (query) => {
  return request({
    url: '/ep/equipment/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询资产主详细
 * @param id
 */
export const getEquipment = (id) => {
  return request({
    url: '/ep/equipment/' + id,
    method: 'get'
  });
};

/**
 * 新增资产主
 * @param data
 */
export const addEquipment = (data) => {
  return request({
    url: '/ep/equipment',
    method: 'post',
    data: data
  });
};

/**
 * 修改资产主
 * @param data
 */
export const updateEquipment = (data) => {
  return request({
    url: '/ep/equipment',
    method: 'put',
    data: data
  });
};

/**
 * 删除资产主
 * @param id
 */
export const delEquipment = (id) => {
  return request({
    url: '/ep/equipment/' + id,
    method: 'delete'
  });
};
