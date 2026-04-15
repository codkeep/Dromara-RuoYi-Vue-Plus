import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { CodeRuleVO, CodeRuleForm, CodeRuleQuery } from '@/api/system/codeRule/types';

/**
 * 查询编码规则主列表
 * @param query
 * @returns {*}
 */

export const listCodeRule = (query?: CodeRuleQuery): AxiosPromise<CodeRuleVO[]> => {
  return request({
    url: '/system/codeRule/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询编码规则主详细
 * @param id
 */
export const getCodeRule = (id: string | number): AxiosPromise<CodeRuleVO> => {
  return request({
    url: '/system/codeRule/' + id,
    method: 'get'
  });
};

/**
 * 新增编码规则主
 * @param data
 */
export const addCodeRule = (data: CodeRuleForm) => {
  return request({
    url: '/system/codeRule',
    method: 'post',
    data: data
  });
};

/**
 * 修改编码规则主
 * @param data
 */
export const updateCodeRule = (data: CodeRuleForm) => {
  return request({
    url: '/system/codeRule',
    method: 'put',
    data: data
  });
};

/**
 * 删除编码规则主
 * @param id
 */
export const delCodeRule = (id: string | number | Array<string | number>) => {
  return request({
    url: '/system/codeRule/' + id,
    method: 'delete'
  });
};
