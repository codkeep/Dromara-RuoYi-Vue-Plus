import request from '@/utils/request';

/**
 * 查询招标供应商列表
 * @param query
 * @returns {*}
 */

export const listTenderSupplier = (query) => {
  return request({
    url: '/co/tenderSupplier/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询招标供应商详细
 * @param id
 */
export const getTenderSupplier = (id) => {
  return request({
    url: '/co/tenderSupplier/' + id,
    method: 'get'
  });
};

/**
 * 新增招标供应商
 * @param data
 */
export const addTenderSupplier = (data) => {
  return request({
    url: '/co/tenderSupplier',
    method: 'post',
    data: data
  });
};

/**
 * 修改招标供应商
 * @param data
 */
export const updateTenderSupplier = (data) => {
  return request({
    url: '/co/tenderSupplier',
    method: 'put',
    data: data
  });
};

/**
 * 删除招标供应商
 * @param id
 */
export const delTenderSupplier = (id) => {
  return request({
    url: '/co/tenderSupplier/' + id,
    method: 'delete'
  });
};
