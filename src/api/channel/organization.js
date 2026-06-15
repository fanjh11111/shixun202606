import request from '@/utils/request'

export function listOrganization(query) {
  return request({
    url: '/channel/organization/list',
    method: 'get',
    params: query
  })
}

export function getOrganization(id) {
  return request({
    url: `/channel/organization/${id}`,
    method: 'get'
  })
}

export function addOrganization(data) {
  return request({
    url: '/channel/organization',
    method: 'post',
    data
  })
}

export function updateOrganization(data) {
  return request({
    url: '/channel/organization',
    method: 'put',
    data
  })
}

export function delOrganization(id) {
  return request({
    url: `/channel/organization/${id}`,
    method: 'delete'
  })
}
