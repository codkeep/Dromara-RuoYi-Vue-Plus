import request from '@/utils/request';

/**
 * 查询分包商综合评价列表
 * @param query
 * @returns {*}
 */

export const listSubcontractorEvaluation = (query) => {
  return request({
    url: '/co/subcontractorEvaluation/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询分包商综合评价详细
 * @param id
 */
export const getSubcontractorEvaluation = (id) => {
  return request({
    url: '/co/subcontractorEvaluation/' + id,
    method: 'get'
  });
};

/**
 * 新增分包商综合评价
 * @param data
 */
export const addSubcontractorEvaluation = (data) => {
  return request({
    url: '/co/subcontractorEvaluation',
    method: 'post',
    data: data
  });
};

/**
 * 修改分包商综合评价
 * @param data
 */
export const updateSubcontractorEvaluation = (data) => {
  return request({
    url: '/co/subcontractorEvaluation',
    method: 'put',
    data: data
  });
};

/**
 * 删除分包商综合评价
 * @param id
 */
export const delSubcontractorEvaluation = (id) => {
  return request({
    url: '/co/subcontractorEvaluation/' + id,
    method: 'delete'
  });
};
