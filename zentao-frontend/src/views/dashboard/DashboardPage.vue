<template>
  <div class="dashboard-container">
    <el-row :gutter="20" class="stat-cards">
      <el-col :span="6">
        <el-card shadow="hover" class="stat-card">
          <div class="stat-content">
            <div class="stat-icon" style="background-color: #409EFF">
              <i class="el-icon-s-goods"></i>
            </div>
            <div class="stat-info">
              <div class="stat-value">{{ dashboard.productCount || 0 }}</div>
              <div class="stat-label">产品数</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card shadow="hover" class="stat-card">
          <div class="stat-content">
            <div class="stat-icon" style="background-color: #67C23A">
              <i class="el-icon-s-cooperation"></i>
            </div>
            <div class="stat-info">
              <div class="stat-value">{{ dashboard.projectCount || 0 }}</div>
              <div class="stat-label">项目数</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card shadow="hover" class="stat-card">
          <div class="stat-content">
            <div class="stat-icon" style="background-color: #E6A23C">
              <i class="el-icon-s-flag"></i>
            </div>
            <div class="stat-info">
              <div class="stat-value">{{ dashboard.activeBugCount || 0 }}</div>
              <div class="stat-label">待处理Bug</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card shadow="hover" class="stat-card">
          <div class="stat-content">
            <div class="stat-icon" style="background-color: #F56C6C">
              <i class="el-icon-s-claim"></i>
            </div>
            <div class="stat-info">
              <div class="stat-value">{{ dashboard.pendingTaskCount || 0 }}</div>
              <div class="stat-label">待办任务</div>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <el-row :gutter="20">
      <el-col :span="12">
        <el-card shadow="hover">
          <div slot="header">
            <span>我的任务</span>
          </div>
          <el-table :data="dashboard.myTasks || []" style="width: 100%" max-height="400">
            <el-table-column prop="name" label="任务名称" show-overflow-tooltip />
            <el-table-column prop="projectName" label="所属项目" width="120" show-overflow-tooltip />
            <el-table-column prop="priority" label="优先级" width="80" align="center">
              <template slot-scope="scope">
                <priority-tag :value="scope.row.priority" />
              </template>
            </el-table-column>
            <el-table-column prop="status" label="状态" width="100" align="center">
              <template slot-scope="scope">
                <status-tag :value="scope.row.status" />
              </template>
            </el-table-column>
          </el-table>
        </el-card>
      </el-col>
      <el-col :span="12">
        <el-card shadow="hover">
          <div slot="header">
            <span>我的Bug</span>
          </div>
          <el-table :data="dashboard.myBugs || []" style="width: 100%" max-height="400">
            <el-table-column prop="title" label="Bug标题" show-overflow-tooltip />
            <el-table-column prop="productName" label="所属产品" width="120" show-overflow-tooltip />
            <el-table-column prop="severity" label="严重程度" width="100" align="center">
              <template slot-scope="scope">
                <el-tag :type="getSeverityType(scope.row.severity)" size="small">
                  {{ scope.row.severity }}
                </el-tag>
              </template>
            </el-table-column>
            <el-table-column prop="status" label="状态" width="100" align="center">
              <template slot-scope="scope">
                <status-tag :value="scope.row.status" />
              </template>
            </el-table-column>
          </el-table>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script>
import StatusTag from '@/components/StatusTag.vue'
import PriorityTag from '@/components/PriorityTag.vue'
import request from '@/utils/request'

export default {
  name: 'DashboardPage',
  components: {
    StatusTag,
    PriorityTag
  },
  data() {
    return {
      dashboard: {
        productCount: 0,
        projectCount: 0,
        activeBugCount: 0,
        pendingTaskCount: 0,
        myTasks: [],
        myBugs: []
      }
    }
  },
  created() {
    this.fetchDashboard()
  },
  methods: {
    fetchDashboard() {
      request({
        url: '/api/dashboard',
        method: 'get'
      }).then(res => {
        this.dashboard = res.data || {}
      }).catch(() => {
        // 仪表盘接口可能尚未实现，使用默认值
      })
    },
    getSeverityType(severity) {
      const map = {
        fatal: 'danger',
        serious: 'warning',
        normal: '',
        minor: 'info'
      }
      return map[severity] || 'info'
    }
  }
}
</script>

<style scoped>
.dashboard-container {
  padding: 0;
}

.stat-cards {
  margin-bottom: 20px;
}

.stat-card {
  cursor: pointer;
}

.stat-content {
  display: flex;
  align-items: center;
}

.stat-icon {
  width: 60px;
  height: 60px;
  border-radius: 8px;
  display: flex;
  align-items: center;
  justify-content: center;
  margin-right: 16px;
}

.stat-icon i {
  font-size: 28px;
  color: #fff;
}

.stat-info {
  flex: 1;
}

.stat-value {
  font-size: 28px;
  font-weight: bold;
  color: #303133;
}

.stat-label {
  font-size: 14px;
  color: #909399;
  margin-top: 4px;
}
</style>
