import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { FileVO, FileForm, FileQuery } from '@/api/system/file/types';

/**
 * 查询文件列表
 * @param query
 * @returns {*}
 */

export const listFile = (query?: FileQuery): AxiosPromise<FileVO[]> => {
  return request({
    url: '/system/file/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询文件详细
 * @param id
 */
export const getFile = (id: string | number): AxiosPromise<FileVO> => {
  return request({
    url: '/system/file/' + id,
    method: 'get'
  });
};

/**
 * 新增文件
 * @param data
 */
export const addFile = (data: FileForm) => {
  return request({
    url: '/system/file',
    method: 'post',
    data: data
  });
};

/**
 * 修改文件
 * @param data
 */
export const updateFile = (data: FileForm) => {
  return request({
    url: '/system/file',
    method: 'put',
    data: data
  });
};

/**
 * 删除文件
 * @param id
 */
export const delFile = (id: string | number | Array<string | number>) => {
  return request({
    url: '/system/file/' + id,
    method: 'delete'
  });
};
