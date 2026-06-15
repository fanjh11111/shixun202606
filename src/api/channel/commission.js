import request from '@/utils/request'

export function listCommissionRule(query) {
  return request({
    url: '/channel/commission/rule/list',
    method: 'get',
    params: query
  })
}

export function saveCommissionRule(data) {
  return request({
    url: '/channel/commission/rule',
    method: data.id ? 'put' : 'post',
    data
  })
}

export function listCommissionDetail(query) {
  return request({
    url: '/channel/commission/detail/list',
    method: 'get',
    params: query
  })
}

export function calculateCommission(recordId) {
  return request({
    url: `/channel/commission/calculate/${recordId}`,
    method: 'post'
  })
}

export function exportCommission(query) {
  return request({
    url: '/channel/commission/export',
    method: 'post',
    params: query,
    responseType: 'blob'
  })
}
