<template>
  <div class="app-container channel-dashboard">
    <el-row :gutter="16">
      <el-col :xs="24" :sm="12" :lg="6" v-for="item in kpis" :key="item.label">
        <el-card shadow="never" class="kpi-card">
          <div class="kpi-label">{{ item.label }}</div>
          <div class="kpi-value">{{ item.value }}</div>
          <div class="kpi-trend">{{ item.trend }}</div>
        </el-card>
      </el-col>
    </el-row>

    <el-row :gutter="16">
      <el-col :xs="24" :lg="16">
        <el-card shadow="never" class="panel-card">
          <template #header>
            <span>核心演示流程</span>
          </template>
          <el-steps :active="4" finish-status="success" align-center>
            <el-step title="创建成员" description="管理员建立社长、队长、队员" />
            <el-step title="绑定层级" description="维护上下级归属关系" />
            <el-step title="配置佣金" description="设置基础佣金与分成比例" />
            <el-step title="业务审核" description="审核通过后生成佣金" />
            <el-step title="统计报表" description="查看校园与人员排行" />
          </el-steps>
        </el-card>
      </el-col>
      <el-col :xs="24" :lg="8">
        <el-card shadow="never" class="panel-card">
          <template #header>
            <span>待办提醒</span>
          </template>
          <el-timeline>
            <el-timeline-item timestamp="今日" type="warning">18 条业务待审核</el-timeline-item>
            <el-timeline-item timestamp="本周" type="primary">2 条佣金规则即将失效</el-timeline-item>
            <el-timeline-item timestamp="本月" type="success">346 条业务已登记</el-timeline-item>
          </el-timeline>
        </el-card>
      </el-col>
    </el-row>

    <el-row :gutter="16">
      <el-col :xs="24" :lg="12">
        <el-card shadow="never" class="panel-card">
          <template #header>
            <span>业务类型占比</span>
          </template>
          <div class="chart-placeholder">
            <div v-for="item in businessMix" :key="item.name" class="bar-row">
              <span>{{ item.name }}</span>
              <el-progress :percentage="item.value" :stroke-width="14" />
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :xs="24" :lg="12">
        <el-card shadow="never" class="panel-card">
          <template #header>
            <span>校园发展排行</span>
          </template>
          <el-table :data="ranking" border stripe>
            <el-table-column label="排名" prop="rank" width="80" align="center" />
            <el-table-column label="校园" prop="campus" />
            <el-table-column label="发展量" prop="count" align="center" />
            <el-table-column label="佣金总额" prop="amount" align="center" />
          </el-table>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup name="ChannelDashboard">
const kpis = [
  { label: '青创社成员', value: '128', trend: '社长 5 / 队长 21 / 队员 102' },
  { label: '本月发展量', value: '346', trend: '移网 186 / 宽带 94 / 二次业务 66' },
  { label: '待审核业务', value: '18', trend: '请校园经理及时处理' },
  { label: '佣金总额', value: '￥42,860', trend: '含上级分成 ￥6,280' }
]

const businessMix = [
  { name: '移网电话卡', value: 54 },
  { name: '宽带', value: 27 },
  { name: '二次业务', value: 19 }
]

const ranking = [
  { rank: 1, campus: '江西财经大学', count: 126, amount: '￥15,680' },
  { rank: 2, campus: '南昌大学', count: 98, amount: '￥12,340' },
  { rank: 3, campus: '九江学院', count: 72, amount: '￥8,920' }
]
</script>

<style scoped lang="scss">
.channel-dashboard {
  .kpi-card,
  .panel-card {
    margin-bottom: 16px;
    border-radius: 6px;
  }

  .kpi-label {
    color: #606266;
    font-size: 13px;
  }

  .kpi-value {
    margin-top: 8px;
    color: #303133;
    font-size: 28px;
    font-weight: 700;
  }

  .kpi-trend {
    margin-top: 6px;
    color: #909399;
    font-size: 12px;
  }

  .chart-placeholder {
    min-height: 210px;
    padding: 12px 0;
  }

  .bar-row {
    display: grid;
    grid-template-columns: 96px 1fr;
    align-items: center;
    gap: 12px;
    margin-bottom: 18px;
  }
}
</style>
