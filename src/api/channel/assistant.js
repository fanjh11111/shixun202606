import request from '@/utils/request'

export function listAssistantKnowledge(query) {
  return request({
    url: '/channel/assistant/knowledge/list',
    method: 'get',
    params: query
  })
}

export function saveAssistantKnowledge(data) {
  return request({
    url: '/channel/assistant/knowledge',
    method: data.id ? 'put' : 'post',
    data
  })
}

export function askAssistant(data) {
  return request({
    url: '/channel/assistant/ask',
    method: 'post',
    data
  })
}
