import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { FolderVO, FolderForm, FolderQuery } from '@/api/tpl/folder/types';

/**
 * 查询模板文件夹列表
 * @param query
 * @returns {*}
 */

export const listFolder = (query?: FolderQuery): AxiosPromise<FolderVO[]> => {
  return request({
    url: '/tpl/folder/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询模板文件夹详细
 * @param id
 */
export const getFolder = (id: string | number): AxiosPromise<FolderVO> => {
  return request({
    url: '/tpl/folder/' + id,
    method: 'get'
  });
};

/**
 * 新增模板文件夹
 * @param data
 */
export const addFolder = (data: FolderForm) => {
  return request({
    url: '/tpl/folder',
    method: 'post',
    data: data
  });
};

/**
 * 修改模板文件夹
 * @param data
 */
export const updateFolder = (data: FolderForm) => {
  return request({
    url: '/tpl/folder',
    method: 'put',
    data: data
  });
};

/**
 * 删除模板文件夹
 * @param id
 */
export const delFolder = (id: string | number | Array<string | number>) => {
  return request({
    url: '/tpl/folder/' + id,
    method: 'delete'
  });
};
