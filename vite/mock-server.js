import { parse } from 'node:url'

const mockToken = 'mock-admin-token'

function sendJson(res, body, statusCode = 200) {
  const text = JSON.stringify(body)
  res.statusCode = statusCode
  res.setHeader('Content-Type', 'application/json;charset=utf-8')
  res.setHeader('Content-Length', Buffer.byteLength(text))
  res.end(text)
}

function sendHtml(res, html) {
  res.statusCode = 200
  res.setHeader('Content-Type', 'text/html;charset=utf-8')
  res.end(html)
}

function ok(extra = {}) {
  return { code: 200, msg: 'mock success', ...extra }
}

function mockRouters() {
  return [
    {
      name: 'System',
      path: '/system',
      hidden: false,
      redirect: 'noRedirect',
      component: 'Layout',
      alwaysShow: true,
      meta: { title: '系统管理', icon: 'system' },
      children: [
        { name: 'User', path: 'user', component: 'system/user/index', meta: { title: '用户管理', icon: 'user' } },
        { name: 'Role', path: 'role', component: 'system/role/index', meta: { title: '角色管理', icon: 'peoples' } },
        { name: 'Menu', path: 'menu', component: 'system/menu/index', meta: { title: '菜单管理', icon: 'tree-table' } },
        { name: 'Dept', path: 'dept', component: 'system/dept/index', meta: { title: '部门管理', icon: 'tree' } },
        { name: 'Post', path: 'post', component: 'system/post/index', meta: { title: '岗位管理', icon: 'post' } },
        { name: 'Dict', path: 'dict', component: 'system/dict/index', meta: { title: '字典管理', icon: 'dict' } },
        { name: 'Config', path: 'config', component: 'system/config/index', meta: { title: '参数设置', icon: 'edit' } },
        { name: 'Notice', path: 'notice', component: 'system/notice/index', meta: { title: '通知公告', icon: 'message' } }
      ]
    },
    {
      name: 'Monitor',
      path: '/monitor',
      hidden: false,
      redirect: 'noRedirect',
      component: 'Layout',
      alwaysShow: true,
      meta: { title: '系统监控', icon: 'monitor' },
      children: [
        { name: 'Online', path: 'online', component: 'monitor/online/index', meta: { title: '在线用户', icon: 'online' } },
        { name: 'Job', path: 'job', component: 'monitor/job/index', meta: { title: '定时任务', icon: 'job' } },
        { name: 'Logininfor', path: 'logininfor', component: 'monitor/logininfor/index', meta: { title: '登录日志', icon: 'logininfor' } },
        { name: 'Operlog', path: 'operlog', component: 'monitor/operlog/index', meta: { title: '操作日志', icon: 'form' } },
        { name: 'Server', path: 'server', component: 'monitor/server/index', meta: { title: '服务监控', icon: 'server' } },
        { name: 'Cache', path: 'cache', component: 'monitor/cache/index', meta: { title: '缓存监控', icon: 'redis' } }
      ]
    },
    {
      name: 'Tool',
      path: '/tool',
      hidden: false,
      redirect: 'noRedirect',
      component: 'Layout',
      alwaysShow: true,
      meta: { title: '系统工具', icon: 'tool' },
      children: [
        { name: 'Build', path: 'build', component: 'tool/build/index', meta: { title: '表单构建', icon: 'build' } },
        { name: 'Gen', path: 'gen', component: 'tool/gen/index', meta: { title: '代码生成', icon: 'code' } },
        { name: 'Swagger', path: 'swagger', component: 'tool/swagger/index', meta: { title: '系统接口', icon: 'swagger' } }
      ]
    }
  ]
}

function defaultResponse(path) {
  if (path.endsWith('/list')) {
    return ok({ rows: [], total: 0 })
  }
  if (path.includes('/server')) {
    return ok({
      data: {
        cpu: { cpuNum: 0, total: 0, sys: 0, used: 0, wait: 0, free: 100 },
        mem: { total: '0G', used: '0G', free: '0G', usage: 0 },
        sys: { computerName: 'mock', computerIp: '127.0.0.1', userDir: '-', osName: 'Mock OS', osArch: '-' },
        jvm: { name: 'Mock JVM', version: '-', startTime: '-', runTime: '-', home: '-', total: '0M', used: '0M', free: '0M', usage: 0 },
        sysFiles: []
      }
    })
  }
  return ok({ data: null, rows: [], total: 0 })
}

export default function createMockServer(enabled) {
  return {
    name: 'local-dev-mock-server',
    configureServer(server) {
      if (!enabled) {
        return
      }

      server.middlewares.use((req, res, next) => {
        const { pathname = '' } = parse(req.url || '')
        const path = pathname.replace(/^\/dev-api/, '')

        if (req.method === 'OPTIONS') {
          res.statusCode = 204
          res.end()
          return
        }

        if (pathname === '/v3/api-docs' || pathname.startsWith('/v3/api-docs/')) {
          sendJson(res, {
            openapi: '3.0.1',
            info: { title: 'Local Mock API', version: 'dev' },
            paths: {}
          })
          return
        }

        if (pathname.startsWith('/dev-api/swagger-ui')) {
          sendHtml(res, `<!doctype html>
<html lang="zh-CN">
<head><meta charset="utf-8"><title>Local Mock API</title></head>
<body style="font-family:Arial,sans-serif;padding:24px;line-height:1.7">
  <h2>Local Mock API</h2>
  <p>当前启用了 Vite 本地 mock 接口，用于前端开发演示。</p>
  <p>接入真实 RuoYi 后端后，将 <code>.env.development</code> 中的 <code>VITE_USE_MOCK</code> 改为 <code>false</code>。</p>
</body>
</html>`)
          return
        }

        if (!pathname.startsWith('/dev-api')) {
          next()
          return
        }

        if (path === '/captchaImage') {
          sendJson(res, ok({ captchaEnabled: false, uuid: 'mock-uuid' }))
          return
        }

        if (path === '/login') {
          sendJson(res, ok({ token: mockToken }))
          return
        }

        if (path === '/logout') {
          sendJson(res, ok())
          return
        }

        if (path === '/getInfo') {
          sendJson(res, ok({
            permissions: ['*:*:*'],
            roles: ['admin'],
            user: {
              userId: 1,
              userName: 'admin',
              nickName: '管理员',
              avatar: ''
            },
            pwdChrtype: '',
            isDefaultModifyPwd: false,
            isPasswordExpired: false
          }))
          return
        }

        if (path === '/getRouters') {
          sendJson(res, ok({ data: mockRouters() }))
          return
        }

        sendJson(res, defaultResponse(path))
      })
    }
  }
}
