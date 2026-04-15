import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { ContractVO, ContractForm, ContractQuery } from '@/api/co/contract/types';

/**
 * 查询公司合同列表
 * @param query
 * @returns {*}
 */

export const listContract = (query?: ContractQuery): AxiosPromise<ContractVO[]> => {
  return request({
    url: '/co/contract/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询公司合同详细
 * @param id
 */
export const getContract = (id: string | number): AxiosPromise<ContractVO> => {
  return request({
    url: '/co/contract/' + id,
    method: 'get'
  });
};

/**
 * 新增公司合同
 * @param data
 */
export const addContract = (data: ContractForm) => {
  return request({
    url: '/co/contract',
    method: 'post',
    data: data
  });
};

/**
 * 修改公司合同
 * @param data
 */
export const updateContract = (data: ContractForm) => {
  return request({
    url: '/co/contract',
    method: 'put',
    data: data
  });
};

/**
 * 删除公司合同
 * @param id
 */
export const delContract = (id: string | number | Array<string | number>) => {
  return request({
    url: '/co/contract/' + id,
    method: 'delete'
  });
};
