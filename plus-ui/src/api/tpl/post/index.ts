import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { PostVO, PostForm, PostQuery } from '@/api/tpl/post/types';

/**
 * 查询模板岗位列表
 * @param query
 * @returns {*}
 */

export const listPost = (query?: PostQuery): AxiosPromise<PostVO[]> => {
  return request({
    url: '/tpl/post/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询模板岗位详细
 * @param id
 */
export const getPost = (id: string | number): AxiosPromise<PostVO> => {
  return request({
    url: '/tpl/post/' + id,
    method: 'get'
  });
};

/**
 * 新增模板岗位
 * @param data
 */
export const addPost = (data: PostForm) => {
  return request({
    url: '/tpl/post',
    method: 'post',
    data: data
  });
};

/**
 * 修改模板岗位
 * @param data
 */
export const updatePost = (data: PostForm) => {
  return request({
    url: '/tpl/post',
    method: 'put',
    data: data
  });
};

/**
 * 删除模板岗位
 * @param id
 */
export const delPost = (id: string | number | Array<string | number>) => {
  return request({
    url: '/tpl/post/' + id,
    method: 'delete'
  });
};
