import request from '@/utils/request'

const useMock = import.meta.env.VITE_USE_MOCK === 'true'

// 获取路由
export const getRouters = () => {
  if (useMock) {
    return Promise.resolve({
      code: 200,
      msg: '操作成功',
      data: []
    })
  }
  return request({
    url: '/getRouters',
    method: 'get'
  })
}
