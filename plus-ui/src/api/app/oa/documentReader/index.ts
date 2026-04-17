import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { DocumentReaderVO, DocumentReaderForm, DocumentReaderQuery } from '@/api/oa/documentReader/types';

/**
 * 查询公文可阅读人员列表
 * @param query
 * @returns {*}
 */

export const listDocumentReader = (query?: DocumentReaderQuery): AxiosPromise<DocumentReaderVO[]> => {
  return request({
    url: '/oa/documentReader/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询公文可阅读人员详细
 * @param id
 */
export const getDocumentReader = (id: string | number): AxiosPromise<DocumentReaderVO> => {
  return request({
    url: '/oa/documentReader/' + id,
    method: 'get'
  });
};

/**
 * 新增公文可阅读人员
 * @param data
 */
export const addDocumentReader = (data: DocumentReaderForm) => {
  return request({
    url: '/oa/documentReader',
    method: 'post',
    data: data
  });
};

/**
 * 修改公文可阅读人员
 * @param data
 */
export const updateDocumentReader = (data: DocumentReaderForm) => {
  return request({
    url: '/oa/documentReader',
    method: 'put',
    data: data
  });
};

/**
 * 删除公文可阅读人员
 * @param id
 */
export const delDocumentReader = (id: string | number | Array<string | number>) => {
  return request({
    url: '/oa/documentReader/' + id,
    method: 'delete'
  });
};
