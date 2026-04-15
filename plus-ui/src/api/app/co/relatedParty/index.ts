import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { RelatedPartyVO, RelatedPartyForm, RelatedPartyQuery } from '@/api/co/relatedParty/types';

/**
 * 查询相关方信息列表
 * @param query
 * @returns {*}
 */

export const listRelatedParty = (query?: RelatedPartyQuery): AxiosPromise<RelatedPartyVO[]> => {
  return request({
    url: '/co/relatedParty/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询相关方信息详细
 * @param id
 */
export const getRelatedParty = (id: string | number): AxiosPromise<RelatedPartyVO> => {
  return request({
    url: '/co/relatedParty/' + id,
    method: 'get'
  });
};

/**
 * 新增相关方信息
 * @param data
 */
export const addRelatedParty = (data: RelatedPartyForm) => {
  return request({
    url: '/co/relatedParty',
    method: 'post',
    data: data
  });
};

/**
 * 修改相关方信息
 * @param data
 */
export const updateRelatedParty = (data: RelatedPartyForm) => {
  return request({
    url: '/co/relatedParty',
    method: 'put',
    data: data
  });
};

/**
 * 删除相关方信息
 * @param id
 */
export const delRelatedParty = (id: string | number | Array<string | number>) => {
  return request({
    url: '/co/relatedParty/' + id,
    method: 'delete'
  });
};
