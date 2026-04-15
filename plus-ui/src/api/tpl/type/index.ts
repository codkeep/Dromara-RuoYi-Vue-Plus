import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { TypeVO, TypeForm, TypeQuery } from '@/api/tpl/type/types';

/**
 * 查询模板类型列表
 * @param query
 * @returns {*}
 */

export const listType = (query?: TypeQuery): AxiosPromise<TypeVO[]> => {
  return request({
    url: '/tpl/type/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询模板类型详细
 * @param id
 */
export const getType = (id: string | number): AxiosPromise<TypeVO> => {
  return request({
    url: '/tpl/type/' + id,
    method: 'get'
  });
};

/**
 * 新增模板类型
 * @param data
 */
export const addType = (data: TypeForm) => {
  return request({
    url: '/tpl/type',
    method: 'post',
    data: data
  });
};

/**
 * 修改模板类型
 * @param data
 */
export const updateType = (data: TypeForm) => {
  return request({
    url: '/tpl/type',
    method: 'put',
    data: data
  });
};

/**
 * 删除模板类型
 * @param id
 */
export const delType = (id: string | number | Array<string | number>) => {
  return request({
    url: '/tpl/type/' + id,
    method: 'delete'
  });
};
