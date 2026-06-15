import request from '@/utils/request'

export function listCampus(query) {
  return request({
    url: '/channel/campus/list',
    method: 'get',
    params: query
  })
}

export function getCampus(id) {
  return request({
    url: `/channel/campus/${id}`,
    method: 'get'
  })
}

export function addCampus(data) {
  return request({
    url: '/channel/campus',
    method: 'post',
    data
  })
}

export function updateCampus(data) {
  return request({
    url: '/channel/campus',
    method: 'put',
    data
  })
}

export function delCampus(id) {
  return request({
    url: `/channel/campus/${id}`,
    method: 'delete'
  })
}
