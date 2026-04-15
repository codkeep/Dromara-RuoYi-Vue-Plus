import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { UserCertificateVO, UserCertificateForm, UserCertificateQuery } from '@/api/system/userCertificate/types';

/**
 * 查询人员证书列表
 * @param query
 * @returns {*}
 */

export const listUserCertificate = (query?: UserCertificateQuery): AxiosPromise<UserCertificateVO[]> => {
  return request({
    url: '/system/userCertificate/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询人员证书详细
 * @param id
 */
export const getUserCertificate = (id: string | number): AxiosPromise<UserCertificateVO> => {
  return request({
    url: '/system/userCertificate/' + id,
    method: 'get'
  });
};

/**
 * 新增人员证书
 * @param data
 */
export const addUserCertificate = (data: UserCertificateForm) => {
  return request({
    url: '/system/userCertificate',
    method: 'post',
    data: data
  });
};

/**
 * 修改人员证书
 * @param data
 */
export const updateUserCertificate = (data: UserCertificateForm) => {
  return request({
    url: '/system/userCertificate',
    method: 'put',
    data: data
  });
};

/**
 * 删除人员证书
 * @param id
 */
export const delUserCertificate = (id: string | number | Array<string | number>) => {
  return request({
    url: '/system/userCertificate/' + id,
    method: 'delete'
  });
};
