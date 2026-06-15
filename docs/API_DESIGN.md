# 江西联通校园青创社渠道管理系统接口设计

## 1. 通用约定

### 1.1 基础路径

```text
开发环境前端代理: /dev-api
后端服务建议: http://localhost:8080
业务接口前缀: /channel
```

### 1.2 统一返回格式

```json
{
  "code": 200,
  "msg": "操作成功",
  "data": {}
}
```

分页列表返回：

```json
{
  "code": 200,
  "msg": "查询成功",
  "rows": [],
  "total": 0
}
```

### 1.3 通用分页参数

| 参数 | 类型 | 必填 | 说明 |
| --- | --- | --- | --- |
| pageNum | number | 否 | 页码，默认 1 |
| pageSize | number | 否 | 每页条数，默认 10 |
| orderByColumn | string | 否 | 排序字段 |
| isAsc | string | 否 | asc 或 desc |

### 1.4 常用枚举

| 类型 | 值 |
| --- | --- |
| 用户角色 | province_admin, city_admin, campus_manager, president, leader, member |
| 账号状态 | enabled, disabled |
| 业务类型 | mobile_card, broadband, secondary |
| 审核状态 | pending, approved, rejected, voided |
| 佣金类型 | self, leader_share, president_share |
| 结算状态 | pending, settled, voided |

## 2. 登录与用户信息

### 2.1 登录

```http
POST /login
```

请求：

```json
{
  "username": "admin",
  "password": "admin123",
  "code": "",
  "uuid": ""
}
```

响应：

```json
{
  "code": 200,
  "msg": "登录成功",
  "token": "Bearer token"
}
```

### 2.2 获取当前用户信息

```http
GET /getInfo
```

响应：

```json
{
  "code": 200,
  "user": {
    "userId": 1,
    "userName": "admin",
    "nickName": "省分管理员",
    "roleKey": "province_admin"
  },
  "roles": ["admin"],
  "permissions": ["*:*:*"]
}
```

### 2.3 获取菜单

```http
GET /getRouters
```

说明：可以沿用若依动态路由，也可以前端先使用静态路由，后端仅返回权限标识。

## 3. 组织与校园

### 3.1 组织机构

| 功能 | 方法 | 路径 |
| --- | --- | --- |
| 查询组织列表 | GET | /channel/organization/list |
| 查询组织详情 | GET | /channel/organization/{id} |
| 新增组织 | POST | /channel/organization |
| 修改组织 | PUT | /channel/organization |
| 删除组织 | DELETE | /channel/organization/{id} |

组织字段：

```json
{
  "id": 1,
  "name": "南昌市分公司",
  "level": "city",
  "parentId": 1,
  "manager": "南昌管理员",
  "phone": "13800000002",
  "status": "enabled"
}
```

### 3.2 校园管理

| 功能 | 方法 | 路径 |
| --- | --- | --- |
| 查询校园列表 | GET | /channel/campus/list |
| 查询校园详情 | GET | /channel/campus/{id} |
| 新增校园 | POST | /channel/campus |
| 修改校园 | PUT | /channel/campus |
| 删除校园 | DELETE | /channel/campus/{id} |

校园字段：

```json
{
  "id": 1,
  "campusName": "江西财经大学",
  "cityId": 2,
  "managerUserId": 10,
  "address": "江西省南昌市",
  "status": "enabled"
}
```

## 4. 青创社与成员层级

### 4.1 青创社管理

| 功能 | 方法 | 路径 |
| --- | --- | --- |
| 查询青创社列表 | GET | /channel/club/list |
| 查询青创社详情 | GET | /channel/club/{id} |
| 新增青创社 | POST | /channel/club |
| 修改青创社 | PUT | /channel/club |
| 删除青创社 | DELETE | /channel/club/{id} |

### 4.2 青创成员

| 功能 | 方法 | 路径 |
| --- | --- | --- |
| 查询成员列表 | GET | /channel/member/list |
| 查询成员详情 | GET | /channel/member/{id} |
| 新增成员 | POST | /channel/member |
| 修改成员 | PUT | /channel/member |
| 删除成员 | DELETE | /channel/member/{id} |
| 启用/禁用成员 | PUT | /channel/member/status |

成员字段：

```json
{
  "id": 100,
  "userId": 100,
  "name": "赵队员",
  "role": "member",
  "campusId": 1,
  "clubId": 1,
  "parentUserId": 88,
  "phone": "13900000003",
  "status": "enabled"
}
```

### 4.3 层级关系调整

```http
POST /channel/member/relation/adjust
```

请求：

```json
{
  "memberUserId": 100,
  "beforeParentUserId": 88,
  "afterParentUserId": 89,
  "reason": "团队调整"
}
```

业务规则：

- 用户不能成为自己的上级或下级。
- 后端必须校验不能形成循环层级。
- 调整关系只影响后续业务，历史业务和佣金保持原记录。

## 5. 业务发展与审核

### 5.1 业务类型

| 功能 | 方法 | 路径 |
| --- | --- | --- |
| 查询业务类型 | GET | /channel/business/type/list |
| 新增业务类型 | POST | /channel/business/type |
| 修改业务类型 | PUT | /channel/business/type |
| 删除业务类型 | DELETE | /channel/business/type/{id} |

### 5.2 业务发展登记

| 功能 | 方法 | 路径 |
| --- | --- | --- |
| 查询业务记录 | GET | /channel/business/record/list |
| 查询业务详情 | GET | /channel/business/record/{id} |
| 提交业务 | POST | /channel/business/record |
| 修改待审核业务 | PUT | /channel/business/record |
| 作废业务 | PUT | /channel/business/record/void |

提交业务请求：

```json
{
  "businessTypeId": 1,
  "customerName": "测试客户A",
  "customerPhone": "13800001111",
  "developerUserId": 100,
  "campusId": 1,
  "remark": "演示数据"
}
```

### 5.3 业务审核

```http
POST /channel/business/audit
```

请求：

```json
{
  "recordId": 1,
  "auditStatus": "approved",
  "auditReason": "资料完整，审核通过"
}
```

业务规则：

- 驳回时 `auditReason` 必填。
- 审核通过后读取当前有效佣金规则。
- 审核通过后自动生成佣金明细。
- 同一业务不得重复生成佣金。

## 6. 佣金管理

### 6.1 佣金规则

| 功能 | 方法 | 路径 |
| --- | --- | --- |
| 查询佣金规则 | GET | /channel/commission/rule/list |
| 新增佣金规则 | POST | /channel/commission/rule |
| 修改佣金规则 | PUT | /channel/commission/rule |
| 启用/禁用规则 | PUT | /channel/commission/rule/status |
| 删除规则 | DELETE | /channel/commission/rule/{id} |

规则字段：

```json
{
  "id": 1,
  "businessTypeId": 2,
  "baseAmount": 200.00,
  "leaderRate": 0.10,
  "presidentRate": 0.05,
  "effectiveStart": "2026-06-01",
  "effectiveEnd": "2026-12-31",
  "status": "enabled"
}
```

业务规则：

- 同一业务类型在同一时间只能存在一条有效规则。
- 佣金计算以业务审核通过时的规则为准。
- 历史佣金不得因规则修改自动变化。

### 6.2 佣金明细

| 功能 | 方法 | 路径 |
| --- | --- | --- |
| 查询佣金明细 | GET | /channel/commission/detail/list |
| 手动触发计算 | POST | /channel/commission/calculate/{recordId} |
| 标记结算 | PUT | /channel/commission/detail/settle |
| 作废佣金 | PUT | /channel/commission/detail/void |
| 导出佣金明细 | POST | /channel/commission/export |

## 7. 统计分析

| 功能 | 方法 | 路径 |
| --- | --- | --- |
| 总览卡片 | GET | /channel/statistics/overview |
| 业务趋势 | GET | /channel/statistics/business-trend |
| 校园排行 | GET | /channel/statistics/campus-ranking |
| 佣金对比 | GET | /channel/statistics/commission-compare |
| 业务类型占比 | GET | /channel/statistics/business-type-ratio |

统计查询参数：

| 参数 | 类型 | 说明 |
| --- | --- | --- |
| provinceId | number | 省分 |
| cityId | number | 地市 |
| campusId | number | 校园 |
| clubId | number | 青创社 |
| userId | number | 成员 |
| businessTypeId | number | 业务类型 |
| beginTime | string | 开始日期 |
| endTime | string | 结束日期 |

## 8. AI 助手

| 功能 | 方法 | 路径 |
| --- | --- | --- |
| 查询知识库 | GET | /channel/assistant/knowledge/list |
| 新增知识 | POST | /channel/assistant/knowledge |
| 修改知识 | PUT | /channel/assistant/knowledge |
| 删除知识 | DELETE | /channel/assistant/knowledge/{id} |
| 问答 | POST | /channel/assistant/ask |

问答请求：

```json
{
  "question": "宽带业务佣金怎么算？"
}
```

问答响应：

```json
{
  "code": 200,
  "msg": "操作成功",
  "data": {
    "answer": "宽带业务佣金以审核通过时生效的佣金规则为准。",
    "source": "commission_rule"
  }
}
```

## 9. 日志与导出

| 功能 | 方法 | 路径 |
| --- | --- | --- |
| 查询登录日志 | GET | /monitor/logininfor/list |
| 查询操作日志 | GET | /monitor/operlog/list |
| 导出成员 | POST | /channel/member/export |
| 导出业务 | POST | /channel/business/record/export |
| 导出佣金 | POST | /channel/commission/export |

## 10. 前后端联调顺序建议

1. 登录、获取用户信息、获取菜单。
2. 组织、校园、青创社基础数据。
3. 成员管理与层级调整。
4. 业务类型、业务登记。
5. 业务审核与佣金自动计算。
6. 佣金明细、结算、导出。
7. 统计分析。
8. AI 助手与日志补充。
