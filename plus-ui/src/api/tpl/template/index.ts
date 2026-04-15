import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { TemplateVO, TemplateForm, TemplateQuery } from '@/api/tpl/template/types';

/**
 * 查询模板列表
 * @param query
 * @returns {*}
 */

export const listTemplate = (query?: TemplateQuery): AxiosPromise<TemplateVO[]> => {
  return request({
    url: '/tpl/template/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询模板详细
 * @param id
 */
export const getTemplate = (id: string | number): AxiosPromise<TemplateVO> => {
  return request({
    url: '/tpl/template/' + id,
    method: 'get'
  });
};

/**
 * 新增模板
 * @param data
 */
export const addTemplate = (data: TemplateForm) => {
  return request({
    url: '/tpl/template',
    method: 'post',
    data: data
  });
};

/**
 * 修改模板
 * @param data
 */
export const updateTemplate = (data: TemplateForm) => {
  return request({
    url: '/tpl/template',
    method: 'put',
    data: data
  });
};

/**
 * 删除模板
 * @param id
 */
export const delTemplate = (id: string | number | Array<string | number>) => {
  return request({
    url: '/tpl/template/' + id,
    method: 'delete'
  });
};
