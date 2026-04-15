import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { UseApplyVO, UseApplyForm, UseApplyQuery } from '@/api/car/useApply/types';

/**
 * 查询出车申请列表
 * @param query
 * @returns {*}
 */

export const listUseApply = (query?: UseApplyQuery): AxiosPromise<UseApplyVO[]> => {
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
export const getUseApply = (id: string | number): AxiosPromise<UseApplyVO> => {
  return request({
    url: '/car/useApply/' + id,
    method: 'get'
  });
};

/**
 * 新增出车申请
 * @param data
 */
export const addUseApply = (data: UseApplyForm) => {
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
export const updateUseApply = (data: UseApplyForm) => {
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
export const delUseApply = (id: string | number | Array<string | number>) => {
  return request({
    url: '/car/useApply/' + id,
    method: 'delete'
  });
};
