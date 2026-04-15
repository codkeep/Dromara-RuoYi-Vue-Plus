import request from '@/utils/request';

/**
 * 查询资产借用归还记录列表
 * @param query
 * @returns {*}
 */

export const listEquipmentBorrowRecord = (query) => {
  return request({
    url: '/ep/equipmentBorrowRecord/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询资产借用归还记录详细
 * @param id
 */
export const getEquipmentBorrowRecord = (id) => {
  return request({
    url: '/ep/equipmentBorrowRecord/' + id,
    method: 'get'
  });
};

/**
 * 新增资产借用归还记录
 * @param data
 */
export const addEquipmentBorrowRecord = (data) => {
  return request({
    url: '/ep/equipmentBorrowRecord',
    method: 'post',
    data: data
  });
};

/**
 * 修改资产借用归还记录
 * @param data
 */
export const updateEquipmentBorrowRecord = (data) => {
  return request({
    url: '/ep/equipmentBorrowRecord',
    method: 'put',
    data: data
  });
};

/**
 * 删除资产借用归还记录
 * @param id
 */
export const delEquipmentBorrowRecord = (id) => {
  return request({
    url: '/ep/equipmentBorrowRecord/' + id,
    method: 'delete'
  });
};
