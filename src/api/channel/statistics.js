import request from '@/utils/request'

export function getChannelOverview(query) {
  return request({
    url: '/channel/statistics/overview',
    method: 'get',
    params: query
  })
}

export function getBusinessTrend(query) {
  return request({
    url: '/channel/statistics/business-trend',
    method: 'get',
    params: query
  })
}

export function getCampusRanking(query) {
  return request({
    url: '/channel/statistics/campus-ranking',
    method: 'get',
    params: query
  })
}

export function getCommissionCompare(query) {
  return request({
    url: '/channel/statistics/commission-compare',
    method: 'get',
    params: query
  })
}
