import request from '@/utils/request'

const useMock = import.meta.env.VITE_USE_MOCK === 'true'

const mockUser = {
  userId: 1,
  userName: 'admin',
  nickName: '省分管理员',
  avatar: ''
}

// 登录方法
export function login(username, password, code, uuid) {
  if (useMock) {
    return new Promise((resolve, reject) => {
      window.setTimeout(() => {
        if (username === 'admin' && password === 'admin123') {
          resolve({ code: 200, msg: '登录成功', token: 'mock-token-admin' })
        } else {
          reject(new Error('演示账号或密码错误，请使用 admin / admin123'))
        }
      }, 300)
    })
  }
  const data = {
    username,
    password,
    code,
    uuid
  }
  return request({
    url: '/login',
    headers: {
      isToken: false,
      repeatSubmit: false
    },
    method: 'post',
    data: data
  })
}

// 注册方法
export function register(data) {
  return request({
    url: '/register',
    headers: {
      isToken: false
    },
    method: 'post',
    data: data
  })
}

// 获取用户详细信息
export function getInfo() {
  if (useMock) {
    return Promise.resolve({
      code: 200,
      msg: '操作成功',
      user: mockUser,
      roles: ['admin'],
      permissions: ['*:*:*'],
      isDefaultModifyPwd: false,
      isPasswordExpired: false,
      pwdChrtype: ''
    })
  }
  return request({
    url: '/getInfo',
    method: 'get'
  })
}

// 解锁屏幕
export function unlockScreen(password) {
  return request({
    url: '/unlockscreen',
    method: 'post',
    data: { password }
  })
}

// 退出方法
export function logout() {
  if (useMock) {
    return Promise.resolve({ code: 200, msg: '退出成功' })
  }
  return request({
    url: '/logout',
    method: 'post'
  })
}

// 获取验证码
export function getCodeImg() {
  if (useMock) {
    return Promise.resolve({
      code: 200,
      captchaEnabled: false,
      uuid: '',
      img: ''
    })
  }
  return request({
    url: '/captchaImage',
    headers: {
      isToken: false
    },
    method: 'get',
    timeout: 20000
  })
}
