import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { DocumentVO, DocumentForm, DocumentQuery } from '@/api/oa/document/types';

/**
 * 查询公文主列表
 * @param query
 * @returns {*}
 */

export const listDocument = (query?: DocumentQuery): AxiosPromise<DocumentVO[]> => {
  return request({
    url: '/oa/document/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询公文主详细
 * @param id
 */
export const getDocument = (id: string | number): AxiosPromise<DocumentVO> => {
  return request({
    url: '/oa/document/' + id,
    method: 'get'
  });
};

/**
 * 新增公文主
 * @param data
 */
export const addDocument = (data: DocumentForm) => {
  return request({
    url: '/oa/document',
    method: 'post',
    data: data
  });
};

/**
 * 修改公文主
 * @param data
 */
export const updateDocument = (data: DocumentForm) => {
  return request({
    url: '/oa/document',
    method: 'put',
    data: data
  });
};

/**
 * 删除公文主
 * @param id
 */
export const delDocument = (id: string | number | Array<string | number>) => {
  return request({
    url: '/oa/document/' + id,
    method: 'delete'
  });
};
