import request from '@/utils/request';

export const listProject = (query) => {
  return request({
    url: '/pj/project/list',
    method: 'get',
    params: query
  });
};

export const getProject = (id) => {
  return request({
    url: '/pj/project/' + id,
    method: 'get'
  });
};
