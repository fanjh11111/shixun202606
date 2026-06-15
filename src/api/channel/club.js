import request from '@/utils/request'

export function listClub(query) {
  return request({
    url: '/channel/club/list',
    method: 'get',
    params: query
  })
}

export function getClub(id) {
  return request({
    url: `/channel/club/${id}`,
    method: 'get'
  })
}

export function addClub(data) {
  return request({
    url: '/channel/club',
    method: 'post',
    data
  })
}

export function updateClub(data) {
  return request({
    url: '/channel/club',
    method: 'put',
    data
  })
}

export function delClub(id) {
  return request({
    url: `/channel/club/${id}`,
    method: 'delete'
  })
}
