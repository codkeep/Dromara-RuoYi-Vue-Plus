import request from '@/utils/request';

/**
 * 查询公司合同列表
 * @param query
 * @returns {*}
 */

export const listContract = (query) => {
  return request({
    url: '/co/contract/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询合同统计
 * @param query
 * @returns {*}
 */
export const getContractStats = (query) => {
  return request({
    url: '/co/contract/stats',
    method: 'get',
    params: query
  });
};

/**
 * 查询公司合同详细
 * @param id
 */
export const getContract = (id) => {
  return request({
    url: '/co/contract/' + id,
    method: 'get'
  });
};

/**
 * 新增公司合同
 * @param data
 */
export const addContract = (data) => {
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
export const updateContract = (data) => {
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
export const delContract = (id) => {
  return request({
    url: '/co/contract/' + id,
    method: 'delete'
  });
};
