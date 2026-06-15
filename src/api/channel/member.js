import request from '@/utils/request'

export function listMember(query) {
  return request({
    url: '/channel/member/list',
    method: 'get',
    params: query
  })
}

export function getMember(id) {
  return request({
    url: `/channel/member/${id}`,
    method: 'get'
  })
}

export function addMember(data) {
  return request({
    url: '/channel/member',
    method: 'post',
    data
  })
}

export function updateMember(data) {
  return request({
    url: '/channel/member',
    method: 'put',
    data
  })
}

export function delMember(id) {
  return request({
    url: `/channel/member/${id}`,
    method: 'delete'
  })
}

export function adjustMemberRelation(data) {
  return request({
    url: '/channel/member/relation/adjust',
    method: 'post',
    data
  })
}
