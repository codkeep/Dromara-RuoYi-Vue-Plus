import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { PermissionQuery, PermissionVO } from '@/api/pj/permission/types';

/**
 * 查询项目权限列表
 * @param query
 * @returns {*}
 */
export const listPermission = (query?: PermissionQuery): AxiosPromise<PermissionVO[]> => {
  return request({
    url: '/pj/permission/list',
    method: 'get',
    params: query
  });
};
