import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { ContractPaymentRecordVO, ContractPaymentRecordForm, ContractPaymentRecordQuery } from '@/api/co/contractPaymentRecord/types';

/**
 * 查询合同收付款记录列表
 * @param query
 * @returns {*}
 */

export const listContractPaymentRecord = (query?: ContractPaymentRecordQuery): AxiosPromise<ContractPaymentRecordVO[]> => {
  return request({
    url: '/co/contractPaymentRecord/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询合同收付款记录详细
 * @param id
 */
export const getContractPaymentRecord = (id: string | number): AxiosPromise<ContractPaymentRecordVO> => {
  return request({
    url: '/co/contractPaymentRecord/' + id,
    method: 'get'
  });
};

/**
 * 新增合同收付款记录
 * @param data
 */
export const addContractPaymentRecord = (data: ContractPaymentRecordForm) => {
  return request({
    url: '/co/contractPaymentRecord',
    method: 'post',
    data: data
  });
};

/**
 * 修改合同收付款记录
 * @param data
 */
export const updateContractPaymentRecord = (data: ContractPaymentRecordForm) => {
  return request({
    url: '/co/contractPaymentRecord',
    method: 'put',
    data: data
  });
};

/**
 * 删除合同收付款记录
 * @param id
 */
export const delContractPaymentRecord = (id: string | number | Array<string | number>) => {
  return request({
    url: '/co/contractPaymentRecord/' + id,
    method: 'delete'
  });
};
