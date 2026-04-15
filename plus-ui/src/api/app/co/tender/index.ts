import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { TenderVO, TenderForm, TenderQuery } from '@/api/co/tender/types';

/**
 * 查询招标主列表
 * @param query
 * @returns {*}
 */

export const listTender = (query?: TenderQuery): AxiosPromise<TenderVO[]> => {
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
export const getTender = (id: string | number): AxiosPromise<TenderVO> => {
  return request({
    url: '/co/tender/' + id,
    method: 'get'
  });
};

/**
 * 新增招标主
 * @param data
 */
export const addTender = (data: TenderForm) => {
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
export const updateTender = (data: TenderForm) => {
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
export const delTender = (id: string | number | Array<string | number>) => {
  return request({
    url: '/co/tender/' + id,
    method: 'delete'
  });
};
