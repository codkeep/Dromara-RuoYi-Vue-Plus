import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { BidVO, BidForm, BidQuery } from '@/api/co/bid/types';

/**
 * 查询投标主列表
 * @param query
 * @returns {*}
 */

export const listBid = (query?: BidQuery): AxiosPromise<BidVO[]> => {
  return request({
    url: '/co/bid/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询投标主详细
 * @param id
 */
export const getBid = (id: string | number): AxiosPromise<BidVO> => {
  return request({
    url: '/co/bid/' + id,
    method: 'get'
  });
};

/**
 * 新增投标主
 * @param data
 */
export const addBid = (data: BidForm) => {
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
export const updateBid = (data: BidForm) => {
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
export const delBid = (id: string | number | Array<string | number>) => {
  return request({
    url: '/co/bid/' + id,
    method: 'delete'
  });
};
