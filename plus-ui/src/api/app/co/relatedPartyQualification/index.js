import request from '@/utils/request';

export const listQualification = (query) => {
  return request({
    url: '/co/relatedPartyQualification/list',
    method: 'get',
    params: query
  });
};

export const getQualification = (id) => {
  return request({
    url: '/co/relatedPartyQualification/' + id,
    method: 'get'
  });
};

export const addQualification = (data) => {
  return request({
    url: '/co/relatedPartyQualification',
    method: 'post',
    data
  });
};

export const updateQualification = (data) => {
  return request({
    url: '/co/relatedPartyQualification',
    method: 'put',
    data
  });
};

export const delQualification = (id) => {
  return request({
    url: '/co/relatedPartyQualification/' + id,
    method: 'delete'
  });
};
