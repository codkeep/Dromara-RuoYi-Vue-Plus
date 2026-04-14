import request from '@/utils/request';

/**
 * 查询会议预约列表
 * @param {Object} query
 * @returns {*}
 */
export function listMeeting(query) {
  return request({
    url: '/demo/meeting/list',
    method: 'get',
    params: query
  });
}

/**
 * 查询会议预约详细
 * @param {string|number} id
 */
export function getMeeting(id) {
  return request({
    url: '/demo/meeting/' + id,
    method: 'get'
  });
}

/**
 * 新增会议预约
 * @param {Object} data
 */
export function addMeeting(data) {
  return request({
    url: '/demo/meeting',
    method: 'post',
    data
  });
}

/**
 * 修改会议预约
 * @param {Object} data
 */
export function updateMeeting(data) {
  return request({
    url: '/demo/meeting',
    method: 'put',
    data
  });
}

/**
 * 删除会议预约
 * @param {string|number|Array<string|number>} id
 */
export function delMeeting(id) {
  return request({
    url: '/demo/meeting/' + id,
    method: 'delete'
  });
}
