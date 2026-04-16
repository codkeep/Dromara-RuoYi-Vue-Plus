import request from '@/utils/request';

/**
 * 查询相关方信息列表
 * @param query
 * @returns {*}
 */

export const listRelatedParty = (query) => {
  return request({
    url: '/co/relatedParty/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询相关方信息详细
 * @param id
 */
export const getRelatedParty = (id) => {
  return request({
    url: '/co/relatedParty/' + id,
    method: 'get'
  });
};

/**
 * 新增相关方信息
 * @param data
 */
export const addRelatedParty = (data) => {
  return request({
    url: '/co/relatedParty',
    method: 'post',
    data: data
  });
};

/**
 * 修改相关方信息
 * @param data
 */
export const updateRelatedParty = (data) => {
  return request({
    url: '/co/relatedParty',
    method: 'put',
    data: data
  });
};

/**
 * 删除相关方信息
 * @param id
 */
export const delRelatedParty = (id) => {
  return request({
    url: '/co/relatedParty/' + id,
    method: 'delete'
  });
};

export const getRelatedPartyStats = () => {
  return request({
    url: '/co/relatedParty/stats',
    method: 'get'
  });
};

export const listRelatedPartyContracts = (partyId, query) => {
  return request({
    url: '/co/relatedParty/' + partyId + '/contracts',
    method: 'get',
    params: query
  });
};

export const listRelatedPartyProjects = (partyId, query) => {
  return request({
    url: '/co/relatedParty/' + partyId + '/projects',
    method: 'get',
    params: query
  });
};
