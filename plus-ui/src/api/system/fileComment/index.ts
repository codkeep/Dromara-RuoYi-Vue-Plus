import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { FileCommentVO, FileCommentForm, FileCommentQuery } from '@/api/system/fileComment/types';

/**
 * 查询文件评论列表
 * @param query
 * @returns {*}
 */

export const listFileComment = (query?: FileCommentQuery): AxiosPromise<FileCommentVO[]> => {
  return request({
    url: '/system/fileComment/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询文件评论详细
 * @param id
 */
export const getFileComment = (id: string | number): AxiosPromise<FileCommentVO> => {
  return request({
    url: '/system/fileComment/' + id,
    method: 'get'
  });
};

/**
 * 新增文件评论
 * @param data
 */
export const addFileComment = (data: FileCommentForm) => {
  return request({
    url: '/system/fileComment',
    method: 'post',
    data: data
  });
};

/**
 * 修改文件评论
 * @param data
 */
export const updateFileComment = (data: FileCommentForm) => {
  return request({
    url: '/system/fileComment',
    method: 'put',
    data: data
  });
};

/**
 * 删除文件评论
 * @param id
 */
export const delFileComment = (id: string | number | Array<string | number>) => {
  return request({
    url: '/system/fileComment/' + id,
    method: 'delete'
  });
};
