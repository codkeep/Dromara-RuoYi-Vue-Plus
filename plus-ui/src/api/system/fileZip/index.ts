import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { FileZipVO, FileZipForm, FileZipQuery } from '@/api/system/fileZip/types';

/**
 * 查询打包历史列表
 * @param query
 * @returns {*}
 */

export const listFileZip = (query?: FileZipQuery): AxiosPromise<FileZipVO[]> => {
  return request({
    url: '/system/fileZip/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询打包历史详细
 * @param id
 */
export const getFileZip = (id: string | number): AxiosPromise<FileZipVO> => {
  return request({
    url: '/system/fileZip/' + id,
    method: 'get'
  });
};

/**
 * 新增打包历史
 * @param data
 */
export const addFileZip = (data: FileZipForm) => {
  return request({
    url: '/system/fileZip',
    method: 'post',
    data: data
  });
};

/**
 * 修改打包历史
 * @param data
 */
export const updateFileZip = (data: FileZipForm) => {
  return request({
    url: '/system/fileZip',
    method: 'put',
    data: data
  });
};

/**
 * 删除打包历史
 * @param id
 */
export const delFileZip = (id: string | number | Array<string | number>) => {
  return request({
    url: '/system/fileZip/' + id,
    method: 'delete'
  });
};
