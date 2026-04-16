import request from '@/utils/request';

/**
 * 查询车辆主列表
 * @param query
 * @returns {*}
 */

export const listVehicle = (query) => {
  return request({
    url: '/car/vehicle/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询车辆主详细
 * @param id
 */
export const getVehicle = (id) => {
  return request({
    url: '/car/vehicle/' + id,
    method: 'get'
  });
};

/**
 * 新增车辆主
 * @param data
 */
export const addVehicle = (data) => {
  return request({
    url: '/car/vehicle',
    method: 'post',
    data: data
  });
};

/**
 * 修改车辆主
 * @param data
 */
export const updateVehicle = (data) => {
  return request({
    url: '/car/vehicle',
    method: 'put',
    data: data
  });
};

/**
 * 删除车辆主
 * @param id
 */
export const delVehicle = (id) => {
  return request({
    url: '/car/vehicle/' + id,
    method: 'delete'
  });
};
