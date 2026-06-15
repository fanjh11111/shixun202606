# 后端基础框架

本目录是“江西联通校园青创社渠道管理系统”的 Spring Boot 后端基础工程。

## 当前完成内容

- Java 8 + Spring Boot 2.7.18 + Maven。
- 已提供统一返回格式、分页返回格式、异常处理、跨域配置。
- 已提供登录、退出、验证码占位、获取用户信息、健康检查接口。
- 已提供组织机构、校园、青创社、成员、成员层级调整、业务类型、业务登记、业务审核、佣金规则、佣金明细、统计图表、AI 助手知识库、操作日志接口。
- 当前使用 `DemoDataService` 内存数据，可以不连接 MySQL 直接启动，方便前后端先联调。
- 已预留 `controller / service / mapper / domain / resources/mapper` 分层结构。
- 已提供 `sql/channel_system.sql`，后续可按该脚本初始化 MySQL。

## 启动后端

```powershell
cd D:\Projects\shixun\backend
mvn spring-boot:run
```

启动成功后访问：

```text
GET http://localhost:8080/channel/health
```

演示账号：

```text
admin / admin123
```

## 常用接口

```text
POST /login
GET  /getInfo
GET  /channel/health
GET  /channel/organization/list
GET  /channel/campus/list
GET  /channel/club/list
GET  /channel/member/list
POST /channel/member/relation/adjust
GET  /channel/business/type/list
GET  /channel/business/record/list
POST /channel/business/record
POST /channel/business/audit
GET  /channel/commission/rule/list
GET  /channel/commission/detail/list
GET  /channel/statistics/overview
GET  /channel/statistics/business-trend
GET  /channel/statistics/campus-ranking
GET  /channel/statistics/commission-compare
GET  /channel/assistant/knowledge/list
POST /channel/assistant/ask
GET  /channel/log/operation/list
```

## 前端切换到真实后端

前端 `.env.development` 中把：

```env
VITE_USE_MOCK = 'true'
```

改成：

```env
VITE_USE_MOCK = 'false'
```

然后分别启动：

```powershell
cd D:\Projects\shixun\backend
mvn spring-boot:run
```

```powershell
cd D:\Projects\shixun
npm.cmd run dev -- --host 127.0.0.1 --port 3000
```

## 后续接 MySQL

当前 `application.yml` 排除了数据源自动配置，保证无数据库也能启动。

接入 MySQL 时：

1. 执行 `sql/channel_system.sql` 初始化数据库。
2. 修改 `src/main/resources/application-db.yml` 里的数据库账号密码。
3. 修改 `src/main/resources/application.yml`，删除：

```yaml
spring:
  autoconfigure:
    exclude:
      - org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration
      - org.mybatis.spring.boot.autoconfigure.MybatisAutoConfiguration
```

4. 将 `DemoDataService` 内存数据逐步替换为真实 `Service + Mapper + XML SQL`。
5. 已有 `ChannelMemberMapper` 和 `mapper/channel/ChannelMemberMapper.xml` 可作为 MyBatis 写法参考。
