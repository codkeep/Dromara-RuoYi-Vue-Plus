import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { StageVO, StageForm, StageQuery } from '@/api/tpl/stage/types';

/**
 * 查询模板阶段列表
 * @param query
 * @returns {*}
 */

export const listStage = (query?: StageQuery): AxiosPromise<StageVO[]> => {
  return request({
    url: '/tpl/stage/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询模板阶段详细
 * @param id
 */
export const getStage = (id: string | number): AxiosPromise<StageVO> => {
  return request({
    url: '/tpl/stage/' + id,
    method: 'get'
  });
};

/**
 * 新增模板阶段
 * @param data
 */
export const addStage = (data: StageForm) => {
  return request({
    url: '/tpl/stage',
    method: 'post',
    data: data
  });
};

/**
 * 修改模板阶段
 * @param data
 */
export const updateStage = (data: StageForm) => {
  return request({
    url: '/tpl/stage',
    method: 'put',
    data: data
  });
};

/**
 * 删除模板阶段
 * @param id
 */
export const delStage = (id: string | number | Array<string | number>) => {
  return request({
    url: '/tpl/stage/' + id,
    method: 'delete'
  });
};
