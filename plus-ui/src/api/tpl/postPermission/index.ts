import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { PostPermissionVO, PostPermissionForm, PostPermissionQuery } from '@/api/tpl/postPermission/types';

/**
 * 查询模板岗位权限列表
 * @param query
 * @returns {*}
 */

export const listPostPermission = (query?: PostPermissionQuery): AxiosPromise<PostPermissionVO[]> => {
  return request({
    url: '/tpl/postPermission/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询模板岗位权限详细
 * @param id
 */
export const getPostPermission = (id: string | number): AxiosPromise<PostPermissionVO> => {
  return request({
    url: '/tpl/postPermission/' + id,
    method: 'get'
  });
};

/**
 * 新增模板岗位权限
 * @param data
 */
export const addPostPermission = (data: PostPermissionForm) => {
  return request({
    url: '/tpl/postPermission',
    method: 'post',
    data: data
  });
};

/**
 * 修改模板岗位权限
 * @param data
 */
export const updatePostPermission = (data: PostPermissionForm) => {
  return request({
    url: '/tpl/postPermission',
    method: 'put',
    data: data
  });
};

/**
 * 删除模板岗位权限
 * @param id
 */
export const delPostPermission = (id: string | number | Array<string | number>) => {
  return request({
    url: '/tpl/postPermission/' + id,
    method: 'delete'
  });
};
