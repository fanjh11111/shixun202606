import request from '@/utils/request'

export function listBusinessType(query) {
  return request({
    url: '/channel/business/type/list',
    method: 'get',
    params: query
  })
}

export function saveBusinessType(data) {
  return request({
    url: '/channel/business/type',
    method: data.id ? 'put' : 'post',
    data
  })
}

export function listBusinessRecord(query) {
  return request({
    url: '/channel/business/record/list',
    method: 'get',
    params: query
  })
}

export function getBusinessRecord(id) {
  return request({
    url: `/channel/business/record/${id}`,
    method: 'get'
  })
}

export function submitBusinessRecord(data) {
  return request({
    url: '/channel/business/record',
    method: 'post',
    data
  })
}

export function auditBusinessRecord(data) {
  return request({
    url: '/channel/business/audit',
    method: 'post',
    data
  })
}
