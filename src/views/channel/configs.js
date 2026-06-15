const commonMetrics = [
  { label: '成员总数', value: '128', hint: '覆盖 5 所校园' },
  { label: '本月发展量', value: '346', hint: '较上月增长 12%' },
  { label: '待审核业务', value: '18', hint: '需校园经理处理' },
  { label: '本月佣金', value: '￥42,860', hint: '含本人佣金与上级分成' }
]

const roleOptions = ['省分管理员', '地市管理员', '校园经理', '社长', '队长', '队员']
const cityOptions = ['南昌市', '九江市', '赣州市', '上饶市', '宜春市']
const campusOptions = ['江西财经大学', '南昌大学', '江西师范大学', '九江学院', '赣南师范大学']
const businessOptions = ['移网电话卡', '宽带', '二次业务']
const statusOptions = ['启用', '禁用', '待审核', '已通过', '已驳回']

export const moduleConfigs = {
  organization: {
    title: '组织机构管理',
    subtitle: '维护省分、地市等渠道管理组织，为校园和人员数据权限提供基础。',
    primaryAction: '新增组织',
    metrics: commonMetrics,
    searchFields: [
      { prop: 'name', label: '组织名称' },
      { prop: 'level', label: '组织层级', type: 'select', options: ['省分', '地市'] },
      { prop: 'status', label: '状态', type: 'select', options: ['启用', '禁用'] }
    ],
    columns: [
      { prop: 'name', label: '组织名称', minWidth: 160 },
      { prop: 'level', label: '层级' },
      { prop: 'manager', label: '负责人' },
      { prop: 'phone', label: '联系电话', minWidth: 140 },
      { prop: 'status', label: '状态', tag: true }
    ],
    rows: [
      { id: 1, name: '江西联通省分', level: '省分', manager: '省分管理员', phone: '13800000001', status: '启用' },
      { id: 2, name: '南昌市分公司', level: '地市', manager: '南昌管理员', phone: '13800000002', status: '启用' },
      { id: 3, name: '九江市分公司', level: '地市', manager: '九江管理员', phone: '13800000003', status: '启用' }
    ],
    formFields: [
      { prop: 'name', label: '组织名称', required: true },
      { prop: 'level', label: '组织层级', type: 'select', options: ['省分', '地市'], required: true },
      { prop: 'manager', label: '负责人' },
      { prop: 'phone', label: '联系电话' },
      { prop: 'status', label: '状态', type: 'select', options: ['启用', '禁用'], defaultValue: '启用' }
    ],
    tips: ['地市组织归属于省分组织，后端需校验组织名称唯一性。', '组织调整会影响数据查看范围，必须记录操作日志。']
  },
  campus: {
    title: '校园管理',
    subtitle: '维护校园基础信息、归属地市和校园经理，为青创社建档提供基础。',
    primaryAction: '新增校园',
    metrics: commonMetrics,
    searchFields: [
      { prop: 'campusName', label: '校园名称' },
      { prop: 'city', label: '所属地市', type: 'select', options: cityOptions },
      { prop: 'status', label: '状态', type: 'select', options: ['启用', '禁用'] }
    ],
    columns: [
      { prop: 'campusName', label: '校园名称', minWidth: 160 },
      { prop: 'city', label: '所属地市' },
      { prop: 'manager', label: '校园经理' },
      { prop: 'clubCount', label: '青创社数量' },
      { prop: 'status', label: '状态', tag: true }
    ],
    rows: [
      { id: 1, campusName: '江西财经大学', city: '南昌市', manager: '刘经理', clubCount: 2, status: '启用' },
      { id: 2, campusName: '南昌大学', city: '南昌市', manager: '周经理', clubCount: 1, status: '启用' },
      { id: 3, campusName: '九江学院', city: '九江市', manager: '陈经理', clubCount: 1, status: '启用' }
    ],
    formFields: [
      { prop: 'campusName', label: '校园名称', required: true },
      { prop: 'city', label: '所属地市', type: 'select', options: cityOptions, required: true },
      { prop: 'manager', label: '校园经理' },
      { prop: 'address', label: '校园地址' },
      { prop: 'status', label: '状态', type: 'select', options: ['启用', '禁用'], defaultValue: '启用' }
    ],
    tips: ['校园名称与所属地市组合应保持唯一。', '校园禁用后不应继续新增青创社和业务记录。']
  },
  club: {
    title: '青创社管理',
    subtitle: '建立校园青创社档案，指定社长并维护社团运行状态。',
    primaryAction: '新增青创社',
    metrics: commonMetrics,
    searchFields: [
      { prop: 'clubName', label: '青创社名称' },
      { prop: 'campusName', label: '所属校园', type: 'select', options: campusOptions },
      { prop: 'status', label: '状态', type: 'select', options: ['启用', '禁用'] }
    ],
    columns: [
      { prop: 'clubName', label: '青创社名称', minWidth: 160 },
      { prop: 'campusName', label: '所属校园', minWidth: 160 },
      { prop: 'president', label: '社长' },
      { prop: 'memberCount', label: '成员数' },
      { prop: 'status', label: '状态', tag: true }
    ],
    rows: [
      { id: 1, clubName: '江财青创一社', campusName: '江西财经大学', president: '王社长', memberCount: 42, status: '启用' },
      { id: 2, clubName: '南大校园先锋社', campusName: '南昌大学', president: '李社长', memberCount: 36, status: '启用' }
    ],
    formFields: [
      { prop: 'clubName', label: '青创社名称', required: true },
      { prop: 'campusName', label: '所属校园', type: 'select', options: campusOptions, required: true },
      { prop: 'president', label: '指定社长' },
      { prop: 'description', label: '社团说明', type: 'textarea' },
      { prop: 'status', label: '状态', type: 'select', options: ['启用', '禁用'], defaultValue: '启用' }
    ],
    tips: ['每个社长必须归属于一个校园青创社。', '调整社长时需要记录调整前后关系、原因和操作人。']
  },
  member: {
    title: '青创成员管理',
    subtitle: '维护社长、队长、队员账号信息，支持角色调整和启用禁用。',
    primaryAction: '新增成员',
    metrics: commonMetrics,
    searchFields: [
      { prop: 'name', label: '成员姓名' },
      { prop: 'role', label: '角色', type: 'select', options: roleOptions },
      { prop: 'status', label: '状态', type: 'select', options: ['启用', '禁用'] }
    ],
    columns: [
      { prop: 'name', label: '姓名' },
      { prop: 'role', label: '角色' },
      { prop: 'campusName', label: '校园', minWidth: 150 },
      { prop: 'parentName', label: '直属上级' },
      { prop: 'phone', label: '手机号', minWidth: 140 },
      { prop: 'status', label: '状态', tag: true }
    ],
    rows: [
      { id: 1, name: '王社长', role: '社长', campusName: '江西财经大学', parentName: '刘经理', phone: '13900000001', status: '启用' },
      { id: 2, name: '张队长', role: '队长', campusName: '江西财经大学', parentName: '王社长', phone: '13900000002', status: '启用' },
      { id: 3, name: '赵队员', role: '队员', campusName: '江西财经大学', parentName: '张队长', phone: '13900000003', status: '启用' }
    ],
    formFields: [
      { prop: 'name', label: '姓名', required: true },
      { prop: 'role', label: '角色', type: 'select', options: roleOptions, required: true },
      { prop: 'campusName', label: '校园', type: 'select', options: campusOptions },
      { prop: 'parentName', label: '直属上级' },
      { prop: 'phone', label: '手机号' },
      { prop: 'status', label: '状态', type: 'select', options: ['启用', '禁用'], defaultValue: '启用' }
    ],
    rowActions: [
      { key: 'disable', label: '禁用账号', icon: 'Lock', type: 'warning', when: { status: '启用' }, patch: { status: '禁用' }, confirm: '禁用后该成员将不能登录或提交新业务，确认继续吗？', message: '账号已禁用' },
      { key: 'enable', label: '启用账号', icon: 'Unlock', type: 'success', when: { status: '禁用' }, patch: { status: '启用' }, message: '账号已启用' }
    ],
    tips: ['同一成员在同一时间只能拥有一个主要青创社角色。', '账号禁用后不能登录，也不能继续提交新的业务记录。']
  },
  relation: {
    title: '层级关系调整',
    subtitle: '维护社长、队长、队员上下级关系，并记录调整原因和历史。',
    primaryAction: '新增调整',
    metrics: commonMetrics,
    searchFields: [
      { prop: 'memberName', label: '成员姓名' },
      { prop: 'beforeParent', label: '原上级' },
      { prop: 'afterParent', label: '新上级' }
    ],
    columns: [
      { prop: 'memberName', label: '成员' },
      { prop: 'role', label: '角色' },
      { prop: 'beforeParent', label: '调整前上级', minWidth: 140 },
      { prop: 'afterParent', label: '调整后上级', minWidth: 140 },
      { prop: 'operator', label: '操作人' },
      { prop: 'adjustTime', label: '调整时间', minWidth: 160 }
    ],
    rows: [
      { id: 1, memberName: '赵队员', role: '队员', beforeParent: '张队长', afterParent: '李队长', operator: '校园经理', adjustTime: '2026-06-15 10:20' }
    ],
    formFields: [
      { prop: 'memberName', label: '调整成员', required: true },
      { prop: 'role', label: '成员角色', type: 'select', options: ['社长', '队长', '队员'], required: true },
      { prop: 'beforeParent', label: '调整前上级' },
      { prop: 'afterParent', label: '调整后上级', required: true },
      { prop: 'reason', label: '调整原因', type: 'textarea', required: true }
    ],
    tips: ['用户不能成为自己的上级或下级，后端需防止循环层级。', '历史业务和历史佣金不得因层级调整而丢失。']
  },
  businessType: {
    title: '业务类型管理',
    subtitle: '维护移网电话卡、宽带、二次业务等可发展的业务类型。',
    primaryAction: '新增业务类型',
    metrics: commonMetrics,
    searchFields: [
      { prop: 'typeName', label: '业务类型' },
      { prop: 'status', label: '状态', type: 'select', options: ['启用', '禁用'] }
    ],
    columns: [
      { prop: 'typeName', label: '业务类型' },
      { prop: 'code', label: '业务编码' },
      { prop: 'needAttachment', label: '需附件' },
      { prop: 'description', label: '说明', minWidth: 180 },
      { prop: 'status', label: '状态', tag: true }
    ],
    rows: [
      { id: 1, typeName: '移网电话卡', code: 'MOBILE_CARD', needAttachment: '否', description: '校园电话卡发展登记', status: '启用' },
      { id: 2, typeName: '宽带', code: 'BROADBAND', needAttachment: '是', description: '校园宽带业务发展登记', status: '启用' },
      { id: 3, typeName: '二次业务', code: 'SECONDARY', needAttachment: '否', description: '存量客户二次业务办理', status: '启用' }
    ],
    formFields: [
      { prop: 'typeName', label: '业务类型', required: true },
      { prop: 'code', label: '业务编码', required: true },
      { prop: 'needAttachment', label: '是否需附件', type: 'select', options: ['是', '否'], defaultValue: '否' },
      { prop: 'description', label: '说明', type: 'textarea' },
      { prop: 'status', label: '状态', type: 'select', options: ['启用', '禁用'], defaultValue: '启用' }
    ],
    tips: ['业务类型必须有效后才能被业务记录引用。', '新增业务类型时需同步配置佣金规则。']
  },
  businessRecord: {
    title: '业务发展登记',
    subtitle: '成员提交客户业务发展申请，管理员后续进行审核。',
    primaryAction: '新增业务记录',
    metrics: commonMetrics,
    searchFields: [
      { prop: 'customerName', label: '客户姓名' },
      { prop: 'businessType', label: '业务类型', type: 'select', options: businessOptions },
      { prop: 'auditStatus', label: '审核状态', type: 'select', options: statusOptions }
    ],
    columns: [
      { prop: 'recordNo', label: '业务编号', minWidth: 160 },
      { prop: 'customerName', label: '客户姓名' },
      { prop: 'businessType', label: '业务类型' },
      { prop: 'developer', label: '发展人员' },
      { prop: 'submitTime', label: '提交时间', minWidth: 160 },
      { prop: 'auditStatus', label: '审核状态', tag: true }
    ],
    rows: [
      { id: 1, recordNo: 'YW20260615001', customerName: '测试客户A', businessType: '宽带', developer: '赵队员', submitTime: '2026-06-15 09:30', auditStatus: '待审核' },
      { id: 2, recordNo: 'YW20260615002', customerName: '测试客户B', businessType: '移网电话卡', developer: '赵队员', submitTime: '2026-06-15 10:10', auditStatus: '已通过' }
    ],
    formFields: [
      { prop: 'customerName', label: '客户姓名', required: true },
      { prop: 'customerPhone', label: '客户手机号', required: true },
      { prop: 'businessType', label: '业务类型', type: 'select', options: businessOptions, required: true },
      { prop: 'developer', label: '发展人员', required: true },
      { prop: 'remark', label: '备注', type: 'textarea' }
    ],
    tips: ['业务编号必须唯一，重复点击提交时不得重复生成记录。', '客户手机号等敏感信息应按角色脱敏显示。']
  },
  businessAudit: {
    title: '业务审核',
    subtitle: '校园经理或管理员审核成员提交的业务，审核通过后触发佣金计算。',
    primaryAction: '人工补录审核',
    metrics: commonMetrics,
    searchFields: [
      { prop: 'recordNo', label: '业务编号' },
      { prop: 'businessType', label: '业务类型', type: 'select', options: businessOptions },
      { prop: 'auditStatus', label: '审核状态', type: 'select', options: ['待审核', '已通过', '已驳回'] }
    ],
    columns: [
      { prop: 'recordNo', label: '业务编号', minWidth: 160 },
      { prop: 'businessType', label: '业务类型' },
      { prop: 'developer', label: '发展人员' },
      { prop: 'auditor', label: '审核人' },
      { prop: 'auditTime', label: '审核时间', minWidth: 160 },
      { prop: 'auditStatus', label: '审核状态', tag: true }
    ],
    rows: [
      { id: 1, recordNo: 'YW20260615001', businessType: '宽带', developer: '赵队员', auditor: '刘经理', auditTime: '-', auditStatus: '待审核' },
      { id: 2, recordNo: 'YW20260615002', businessType: '移网电话卡', developer: '赵队员', auditor: '刘经理', auditTime: '2026-06-15 11:00', auditStatus: '已通过' }
    ],
    formFields: [
      { prop: 'recordNo', label: '业务编号', required: true },
      { prop: 'auditStatus', label: '审核结论', type: 'select', options: ['已通过', '已驳回'], required: true },
      { prop: 'auditReason', label: '审核意见', type: 'textarea' }
    ],
    rowActions: [
      { key: 'approve', label: '审核通过', icon: 'CircleCheck', type: 'success', when: { auditStatus: '待审核' }, patch: { auditStatus: '已通过', auditTime: '当前时间' }, confirm: '审核通过后将触发佣金计算，确认通过吗？', message: '业务已审核通过' },
      { key: 'reject', label: '审核驳回', icon: 'CircleClose', type: 'danger', when: { auditStatus: '待审核' }, patch: { auditStatus: '已驳回', auditTime: '当前时间' }, confirm: '确认驳回该业务申请吗？', message: '业务已驳回' }
    ],
    tips: ['审核驳回时驳回原因不能为空。', '审核通过后按通过时有效佣金规则生成佣金明细。']
  },
  commissionRule: {
    title: '佣金规则配置',
    subtitle: '配置不同业务类型的基础佣金、社长分成比例和队长分成比例。',
    primaryAction: '新增佣金规则',
    metrics: commonMetrics,
    searchFields: [
      { prop: 'businessType', label: '业务类型', type: 'select', options: businessOptions },
      { prop: 'status', label: '状态', type: 'select', options: ['启用', '禁用'] }
    ],
    columns: [
      { prop: 'businessType', label: '业务类型' },
      { prop: 'baseAmount', label: '基础佣金' },
      { prop: 'leaderRate', label: '队长比例' },
      { prop: 'presidentRate', label: '社长比例' },
      { prop: 'effectiveRange', label: '有效期', minWidth: 220 },
      { prop: 'status', label: '状态', tag: true }
    ],
    rows: [
      { id: 1, businessType: '宽带', baseAmount: '200.00', leaderRate: '10%', presidentRate: '5%', effectiveRange: '2026-06-01 至 2026-12-31', status: '启用' },
      { id: 2, businessType: '移网电话卡', baseAmount: '80.00', leaderRate: '8%', presidentRate: '4%', effectiveRange: '2026-06-01 至 2026-12-31', status: '启用' }
    ],
    formFields: [
      { prop: 'businessType', label: '业务类型', type: 'select', options: businessOptions, required: true },
      { prop: 'baseAmount', label: '基础佣金', type: 'number', precision: 2, required: true },
      { prop: 'leaderRate', label: '队长比例' },
      { prop: 'presidentRate', label: '社长比例' },
      { prop: 'effectiveRange', label: '有效期说明' },
      { prop: 'status', label: '状态', type: 'select', options: ['启用', '禁用'], defaultValue: '启用' }
    ],
    rowActions: [
      { key: 'disable', label: '禁用规则', icon: 'Close', type: 'warning', when: { status: '启用' }, patch: { status: '禁用' }, confirm: '禁用后后续业务不会再使用该佣金规则，确认继续吗？', message: '佣金规则已禁用' },
      { key: 'enable', label: '启用规则', icon: 'Check', type: 'success', when: { status: '禁用' }, patch: { status: '启用' }, message: '佣金规则已启用' }
    ],
    tips: ['同一业务类型在同一时间只能有一条有效佣金规则。', '规则修改只影响后续审核通过的业务，历史佣金不得自动变化。']
  },
  commissionDetail: {
    title: '佣金明细查询',
    subtitle: '查看本人佣金、队长分成、社长分成及计算依据。',
    primaryAction: '新增调整记录',
    metrics: commonMetrics,
    searchFields: [
      { prop: 'recordNo', label: '业务编号' },
      { prop: 'receiver', label: '收款人员' },
      { prop: 'settleStatus', label: '结算状态', type: 'select', options: ['待结算', '已结算', '作废'] }
    ],
    columns: [
      { prop: 'recordNo', label: '业务编号', minWidth: 160 },
      { prop: 'receiver', label: '收款人员' },
      { prop: 'commissionType', label: '佣金类型' },
      { prop: 'baseAmount', label: '基础金额' },
      { prop: 'rate', label: '分成比例' },
      { prop: 'amount', label: '最终金额' },
      { prop: 'settleStatus', label: '结算状态', tag: true }
    ],
    rows: [
      { id: 1, recordNo: 'YW20260615002', receiver: '赵队员', commissionType: '本人佣金', baseAmount: '80.00', rate: '100%', amount: '80.00', settleStatus: '待结算' },
      { id: 2, recordNo: 'YW20260615002', receiver: '张队长', commissionType: '队长分成', baseAmount: '80.00', rate: '8%', amount: '6.40', settleStatus: '待结算' }
    ],
    formFields: [
      { prop: 'recordNo', label: '业务编号', required: true },
      { prop: 'receiver', label: '收款人员', required: true },
      { prop: 'commissionType', label: '佣金类型', type: 'select', options: ['本人佣金', '队长分成', '社长分成'], required: true },
      { prop: 'amount', label: '最终金额', type: 'number', precision: 2 },
      { prop: 'settleStatus', label: '结算状态', type: 'select', options: ['待结算', '已结算', '作废'] }
    ],
    rowActions: [
      { key: 'settle', label: '标记结算', icon: 'CircleCheck', type: 'success', when: { settleStatus: '待结算' }, patch: { settleStatus: '已结算' }, confirm: '确认将该佣金明细标记为已结算吗？', message: '佣金已标记结算' },
      { key: 'void', label: '作废佣金', icon: 'CircleClose', type: 'danger', when: { settleStatus: '待结算' }, patch: { settleStatus: '作废' }, confirm: '确认作废该佣金明细吗？', message: '佣金已作废' }
    ],
    tips: ['佣金金额统一保留两位小数。', '系统应防止同一业务重复生成佣金记录。']
  },
  statistics: {
    title: '统计分析',
    subtitle: '按地市、校园、人员、业务类型和时间范围统计业务与佣金。',
    primaryAction: '新增统计口径',
    metrics: commonMetrics,
    searchFields: [
      { prop: 'dimension', label: '统计维度', type: 'select', options: ['省分', '地市', '校园', '青创社', '人员'] },
      { prop: 'businessType', label: '业务类型', type: 'select', options: businessOptions },
      { prop: 'dateRange', label: '统计周期', type: 'daterange' }
    ],
    columns: [
      { prop: 'dimension', label: '统计对象', minWidth: 160 },
      { prop: 'memberCount', label: '成员数' },
      { prop: 'businessCount', label: '发展量' },
      { prop: 'approvedCount', label: '审核通过' },
      { prop: 'commissionAmount', label: '佣金总额' },
      { prop: 'rank', label: '排行' }
    ],
    rows: [
      { id: 1, dimension: '江西财经大学', memberCount: 42, businessCount: 126, approvedCount: 118, commissionAmount: '￥15,680', rank: 1 },
      { id: 2, dimension: '南昌大学', memberCount: 36, businessCount: 98, approvedCount: 91, commissionAmount: '￥12,340', rank: 2 }
    ],
    formFields: [
      { prop: 'dimension', label: '统计对象' },
      { prop: 'memberCount', label: '成员数', type: 'number' },
      { prop: 'businessCount', label: '发展量', type: 'number' },
      { prop: 'commissionAmount', label: '佣金总额' }
    ],
    tips: ['统计图表后续可接入 ECharts，展示柱状图、折线图和饼图。', '统计结果应与业务和佣金明细数据一致。']
  },
  assistant: {
    title: 'AI 业务助手',
    subtitle: '预留业务咨询问答能力，用于回答业务类型、发展流程、佣金规则和系统使用问题。',
    primaryAction: '新增知识问答',
    metrics: commonMetrics,
    searchFields: [
      { prop: 'question', label: '问题关键词' },
      { prop: 'category', label: '知识分类', type: 'select', options: ['业务流程', '佣金规则', '系统使用'] }
    ],
    columns: [
      { prop: 'question', label: '常见问题', minWidth: 220 },
      { prop: 'category', label: '分类' },
      { prop: 'answer', label: '回答摘要', minWidth: 260 },
      { prop: 'status', label: '状态', tag: true }
    ],
    rows: [
      { id: 1, question: '宽带业务如何提交？', category: '业务流程', answer: '选择业务类型为宽带，填写客户信息并上传证明材料。', status: '启用' },
      { id: 2, question: '佣金按什么规则计算？', category: '佣金规则', answer: '以业务审核通过时有效佣金规则为准。', status: '启用' }
    ],
    formFields: [
      { prop: 'question', label: '问题', required: true },
      { prop: 'category', label: '分类', type: 'select', options: ['业务流程', '佣金规则', '系统使用'], required: true },
      { prop: 'answer', label: '回答', type: 'textarea', required: true },
      { prop: 'status', label: '状态', type: 'select', options: ['启用', '禁用'], defaultValue: '启用' }
    ],
    tips: ['AI 助手属于进阶功能，核心业务完成后再接入真实模型或规则问答。', '当前阶段先维护可复用的业务知识库结构。']
  }
}
