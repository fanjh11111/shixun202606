<template>
  <div class="app-container channel-module-page">
    <el-row :gutter="16" class="summary-row">
      <el-col :xs="24" :sm="12" :lg="6" v-for="item in metrics" :key="item.label">
        <el-card shadow="never" class="metric-card">
          <div class="metric-label">{{ item.label }}</div>
          <div class="metric-value">{{ item.value }}</div>
          <div class="metric-hint">{{ item.hint }}</div>
        </el-card>
      </el-col>
    </el-row>

    <el-card shadow="never" class="module-card">
      <template #header>
        <div class="module-header">
          <div>
            <h2>{{ title }}</h2>
            <p>{{ subtitle }}</p>
          </div>
          <el-button type="primary" icon="Plus" @click="handleAdd">{{ primaryAction }}</el-button>
        </div>
      </template>

      <el-form :model="queryParams" :inline="true" label-width="88px" class="query-form">
        <el-form-item v-for="field in searchFields" :key="field.prop" :label="field.label">
          <el-select
            v-if="field.type === 'select'"
            v-model="queryParams[field.prop]"
            :placeholder="field.placeholder || '请选择'"
            clearable
            style="width: 220px"
          >
            <el-option v-for="option in field.options" :key="option" :label="option" :value="option" />
          </el-select>
          <el-date-picker
            v-else-if="field.type === 'daterange'"
            v-model="queryParams[field.prop]"
            type="daterange"
            value-format="YYYY-MM-DD"
            range-separator="-"
            start-placeholder="开始日期"
            end-placeholder="结束日期"
          />
          <el-input
            v-else
            v-model="queryParams[field.prop]"
            :placeholder="field.placeholder || '请输入'"
            clearable
            style="width: 220px"
            @keyup.enter="handleQuery"
          />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" icon="Search" @click="handleQuery">搜索</el-button>
          <el-button icon="Refresh" @click="resetQuery">重置</el-button>
        </el-form-item>
      </el-form>

      <el-row :gutter="10" class="mb8">
        <el-col :span="1.5">
          <el-button type="success" plain icon="Edit" :disabled="single" @click="handleEdit()">修改</el-button>
        </el-col>
        <el-col :span="1.5">
          <el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete()">删除</el-button>
        </el-col>
        <el-col :span="1.5">
          <el-button type="warning" plain icon="Download" @click="handleExport">导出</el-button>
        </el-col>
      </el-row>

      <el-table :data="pagedRows" border stripe @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="50" align="center" />
        <el-table-column
          v-for="column in columns"
          :key="column.prop"
          :label="column.label"
          :prop="column.prop"
          :min-width="column.minWidth || 120"
          :align="column.align || 'center'"
          show-overflow-tooltip
        >
          <template #default="scope">
            <el-tag v-if="column.tag" :type="resolveTagType(scope.row[column.prop])">
              {{ scope.row[column.prop] }}
            </el-tag>
            <span v-else>{{ scope.row[column.prop] }}</span>
          </template>
        </el-table-column>
        <el-table-column label="操作" align="center" width="220" fixed="right">
          <template #default="scope">
            <el-tooltip content="查看" placement="top">
              <el-button link type="primary" icon="View" @click="handleView(scope.row)" />
            </el-tooltip>
            <el-tooltip content="修改" placement="top">
              <el-button link type="primary" icon="Edit" @click="handleEdit(scope.row)" />
            </el-tooltip>
            <el-tooltip v-for="action in visibleRowActions(scope.row)" :key="action.key" :content="action.label" placement="top">
              <el-button link :type="action.type || 'primary'" :icon="action.icon" @click="handleRowAction(action, scope.row)" />
            </el-tooltip>
            <el-tooltip content="删除" placement="top">
              <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)" />
            </el-tooltip>
          </template>
        </el-table-column>
      </el-table>

      <pagination
        v-show="filteredRows.length > 0"
        :total="filteredRows.length"
        v-model:page="pageNum"
        v-model:limit="pageSize"
      />
    </el-card>

    <el-card v-if="tips.length" shadow="never" class="module-card">
      <template #header>
        <span>业务规则提示</span>
      </template>
      <el-alert
        v-for="tip in tips"
        :key="tip"
        :title="tip"
        type="info"
        show-icon
        :closable="false"
        class="tip-alert"
      />
    </el-card>

    <el-dialog :title="dialogTitle" v-model="open" width="660px" append-to-body>
      <el-form :model="form" :rules="rules" ref="formRef" label-width="112px">
        <el-form-item v-for="field in formFields" :key="field.prop" :label="field.label" :prop="field.prop">
          <el-select
            v-if="field.type === 'select'"
            v-model="form[field.prop]"
            :placeholder="field.placeholder || '请选择'"
            :disabled="mode === 'view' || field.disabled"
            clearable
            style="width: 100%"
          >
            <el-option v-for="option in field.options" :key="option" :label="option" :value="option" />
          </el-select>
          <el-date-picker
            v-else-if="field.type === 'date'"
            v-model="form[field.prop]"
            type="date"
            value-format="YYYY-MM-DD"
            placeholder="请选择日期"
            :disabled="mode === 'view' || field.disabled"
            style="width: 100%"
          />
          <el-input-number
            v-else-if="field.type === 'number'"
            v-model="form[field.prop]"
            :min="0"
            :precision="field.precision || 0"
            :disabled="mode === 'view' || field.disabled"
            style="width: 100%"
          />
          <el-input
            v-else-if="field.type === 'textarea'"
            v-model="form[field.prop]"
            type="textarea"
            :rows="3"
            :disabled="mode === 'view' || field.disabled"
            :placeholder="field.placeholder || '请输入'"
          />
          <el-input v-else v-model="form[field.prop]" :disabled="mode === 'view' || field.disabled" :placeholder="field.placeholder || '请输入'" />
        </el-form-item>
      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button v-if="mode !== 'view'" type="primary" @click="submitForm">确定</el-button>
          <el-button @click="open = false">{{ mode === 'view' ? '关闭' : '取消' }}</el-button>
        </div>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ElMessage, ElMessageBox } from 'element-plus'

const props = defineProps({
  title: { type: String, required: true },
  subtitle: { type: String, default: '' },
  primaryAction: { type: String, default: '新增' },
  metrics: { type: Array, default: () => [] },
  searchFields: { type: Array, default: () => [] },
  columns: { type: Array, default: () => [] },
  rows: { type: Array, default: () => [] },
  formFields: { type: Array, default: () => [] },
  tips: { type: Array, default: () => [] },
  rowActions: { type: Array, default: () => [] }
})

const pageNum = ref(1)
const pageSize = ref(10)
const open = ref(false)
const dialogTitle = ref('')
const selectedRows = ref([])
const localRows = ref([])
const queryParams = reactive({})
const form = reactive({})
const formRef = ref()
const mode = ref('add')
const editingId = ref(undefined)

const rules = computed(() => {
  return props.formFields.reduce((result, field) => {
    if (field.required) {
      result[field.prop] = [{ required: true, message: `${field.label}不能为空`, trigger: field.type === 'select' ? 'change' : 'blur' }]
    }
    return result
  }, {})
})

const single = computed(() => selectedRows.value.length !== 1)
const multiple = computed(() => selectedRows.value.length === 0)
const filteredRows = computed(() => {
  return localRows.value.filter((row) => {
    return props.searchFields.every((field) => {
      const value = queryParams[field.prop]
      if (!value || (Array.isArray(value) && value.length === 0)) return true
      if (field.type === 'daterange') return true
      return String(row[field.prop] || '').includes(String(value))
    })
  })
})
const pagedRows = computed(() => {
  const start = (pageNum.value - 1) * pageSize.value
  return filteredRows.value.slice(start, start + pageSize.value)
})

watch(
  () => props.rows,
  (rows) => {
    localRows.value = cloneRows(rows)
  },
  { immediate: true, deep: true }
)

function cloneRows(rows) {
  return rows.map((row) => ({ ...row }))
}

function initQuery() {
  props.searchFields.forEach((field) => {
    queryParams[field.prop] = field.type === 'daterange' ? [] : ''
  })
}

function resetFormData(row = {}) {
  props.formFields.forEach((field) => {
    form[field.prop] = row[field.prop] ?? field.defaultValue ?? ''
  })
}

function resolveTagType(value) {
  const map = {
    启用: 'success',
    正常: 'success',
    通过: 'success',
    已通过: 'success',
    待审核: 'warning',
    待结算: 'warning',
    驳回: 'danger',
    已驳回: 'danger',
    禁用: 'info',
    作废: 'info',
    已结算: 'success'
  }
  return map[value] || 'primary'
}

function visibleRowActions(row) {
  return props.rowActions.filter((action) => {
    if (!action.when) return true
    return Object.entries(action.when).every(([key, value]) => row[key] === value)
  })
}

function handleQuery() {
  pageNum.value = 1
  ElMessage.success('已根据当前条件刷新列表')
}

function resetQuery() {
  initQuery()
  handleQuery()
}

function handleAdd() {
  mode.value = 'add'
  editingId.value = undefined
  dialogTitle.value = props.primaryAction
  resetFormData()
  open.value = true
}

function handleView(row) {
  mode.value = 'view'
  editingId.value = row.id
  dialogTitle.value = `查看${props.title}`
  resetFormData(row)
  open.value = true
}

function handleEdit(row) {
  const target = row?.id ? row : selectedRows.value[0]
  if (!target) return
  mode.value = 'edit'
  editingId.value = target.id
  dialogTitle.value = `修改${props.title}`
  resetFormData(target)
  open.value = true
}

function handleDelete(row) {
  const targets = row?.id ? [row] : selectedRows.value
  if (!targets.length) return
  ElMessageBox.confirm(`确认删除选中的 ${targets.length} 条数据吗？`, '系统提示', { type: 'warning' })
    .then(() => {
      const ids = targets.map((item) => item.id)
      localRows.value = localRows.value.filter((item) => !ids.includes(item.id))
      selectedRows.value = []
      ElMessage.success('删除成功')
    })
    .catch(() => {})
}

function handleExport() {
  const header = props.columns.map((column) => column.label)
  const body = filteredRows.value.map((row) => props.columns.map((column) => row[column.prop] ?? ''))
  const csv = [header, ...body].map((line) => line.map(csvCell).join(',')).join('\n')
  const blob = new Blob(['\ufeff' + csv], { type: 'text/csv;charset=utf-8;' })
  const link = document.createElement('a')
  link.href = URL.createObjectURL(blob)
  link.download = `${props.title}.csv`
  link.click()
  URL.revokeObjectURL(link.href)
  ElMessage.success('已导出当前查询结果')
}

function csvCell(value) {
  return `"${String(value).replaceAll('"', '""')}"`
}

function submitForm() {
  formRef.value.validate((valid) => {
    if (!valid) return
    if (mode.value === 'add') {
      localRows.value.unshift({ id: nextId(), ...form })
      ElMessage.success('新增成功')
    } else {
      const index = localRows.value.findIndex((item) => item.id === editingId.value)
      if (index !== -1) localRows.value[index] = { ...localRows.value[index], ...form }
      ElMessage.success('修改成功')
    }
    open.value = false
  })
}

function nextId() {
  return Math.max(0, ...localRows.value.map((item) => Number(item.id) || 0)) + 1
}

function handleRowAction(action, row) {
  if (action.confirm) {
    ElMessageBox.confirm(action.confirm, '系统提示', { type: 'warning' })
      .then(() => applyRowAction(action, row))
      .catch(() => {})
    return
  }
  applyRowAction(action, row)
}

function applyRowAction(action, row) {
  const index = localRows.value.findIndex((item) => item.id === row.id)
  if (index === -1) return
  localRows.value[index] = { ...localRows.value[index], ...(action.patch || {}) }
  ElMessage.success(action.message || '操作成功')
}

function handleSelectionChange(selection) {
  selectedRows.value = selection
}

initQuery()
</script>

<style scoped lang="scss">
.channel-module-page {
  .summary-row {
    margin-bottom: 16px;
  }

  .metric-card {
    margin-bottom: 16px;
    border-radius: 6px;
  }

  .metric-label {
    color: #606266;
    font-size: 13px;
  }

  .metric-value {
    margin-top: 8px;
    color: #303133;
    font-size: 26px;
    font-weight: 700;
  }

  .metric-hint {
    margin-top: 6px;
    color: #909399;
    font-size: 12px;
  }

  .module-card {
    margin-bottom: 16px;
    border-radius: 6px;
  }

  .module-header {
    display: flex;
    align-items: center;
    justify-content: space-between;
    gap: 16px;
  }

  .module-header h2 {
    margin: 0;
    font-size: 18px;
    font-weight: 700;
  }

  .module-header p {
    margin: 6px 0 0;
    color: #606266;
    font-size: 13px;
  }

  .query-form {
    margin-bottom: 8px;
  }

  .tip-alert + .tip-alert {
    margin-top: 8px;
  }
}
</style>
