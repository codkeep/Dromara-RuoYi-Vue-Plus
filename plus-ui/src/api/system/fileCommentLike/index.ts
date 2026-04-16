import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { FileCommentLikeVO, FileCommentLikeForm, FileCommentLikeQuery } from '@/api/system/fileCommentLike/types';

/**
 * 查询文件评论点赞列表
 * @param query
 * @returns {*}
 */

export const listFileCommentLike = (query?: FileCommentLikeQuery): AxiosPromise<FileCommentLikeVO[]> => {
  return request({
    url: '/system/fileCommentLike/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询文件评论点赞详细
 * @param id
 */
export const getFileCommentLike = (id: string | number): AxiosPromise<FileCommentLikeVO> => {
  return request({
    url: '/system/fileCommentLike/' + id,
    method: 'get'
  });
};

/**
 * 新增文件评论点赞
 * @param data
 */
export const addFileCommentLike = (data: FileCommentLikeForm) => {
  return request({
    url: '/system/fileCommentLike',
    method: 'post',
    data: data
  });
};

/**
 * 修改文件评论点赞
 * @param data
 */
export const updateFileCommentLike = (data: FileCommentLikeForm) => {
  return request({
    url: '/system/fileCommentLike',
    method: 'put',
    data: data
  });
};

/**
 * 删除文件评论点赞
 * @param id
 */
export const delFileCommentLike = (id: string | number | Array<string | number>) => {
  return request({
    url: '/system/fileCommentLike/' + id,
    method: 'delete'
  });
};
