import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { EquipmentBorrowRecordVO, EquipmentBorrowRecordForm, EquipmentBorrowRecordQuery } from '@/api/ep/equipmentBorrowRecord/types';

/**
 * 查询资产借用归还记录列表
 * @param query
 * @returns {*}
 */

export const listEquipmentBorrowRecord = (query?: EquipmentBorrowRecordQuery): AxiosPromise<EquipmentBorrowRecordVO[]> => {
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
export const getEquipmentBorrowRecord = (id: string | number): AxiosPromise<EquipmentBorrowRecordVO> => {
  return request({
    url: '/ep/equipmentBorrowRecord/' + id,
    method: 'get'
  });
};

/**
 * 新增资产借用归还记录
 * @param data
 */
export const addEquipmentBorrowRecord = (data: EquipmentBorrowRecordForm) => {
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
export const updateEquipmentBorrowRecord = (data: EquipmentBorrowRecordForm) => {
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
export const delEquipmentBorrowRecord = (id: string | number | Array<string | number>) => {
  return request({
    url: '/ep/equipmentBorrowRecord/' + id,
    method: 'delete'
  });
};
