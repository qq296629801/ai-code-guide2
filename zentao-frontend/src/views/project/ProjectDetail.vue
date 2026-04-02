<template>
  <div class="project-detail">
    <el-card shadow="hover">
      <div slot="header">
        <el-button icon="el-icon-back" size="small" @click="handleBack">返回</el-button>
        <span style="margin-left: 16px;">项目详情</span>
      </div>
      <el-descriptions :column="2" border>
        <el-descriptions-item label="项目名称">{{ project.name }}</el-descriptions-item>
        <el-descriptions-item label="项目编码">{{ project.code }}</el-descriptions-item>
        <el-descriptions-item label="项目经理">{{ project.managerName }}</el-descriptions-item>
        <el-descriptions-item label="状态">
          <status-tag :value="project.status" />
        </el-descriptions-item>
        <el-descriptions-item label="开始日期">{{ project.startDate }}</el-descriptions-item>
        <el-descriptions-item label="结束日期">{{ project.endDate }}</el-descriptions-item>
        <el-descriptions-item label="描述" :span="2">{{ project.description || '暂无描述' }}</el-descriptions-item>
        <el-descriptions-item label="创建时间">{{ project.createTime }}</el-descriptions-item>
      </el-descriptions>

      <div style="margin-top: 20px;">
        <el-button type="primary" @click="handleViewSprints">迭代管理</el-button>
        <el-button type="success" @click="handleViewTasks">任务管理</el-button>
      </div>
    </el-card>
  </div>
</template>

<script>
import { fetchProjectDetail } from '@/api/project'
import StatusTag from '@/components/StatusTag.vue'

export default {
  name: 'ProjectDetail',
  components: {
    StatusTag
  },
  data() {
    return {
      project: {}
    }
  },
  created() {
    this.fetchDetail()
  },
  methods: {
    fetchDetail() {
      const id = this.$route.params.id
      fetchProjectDetail(id).then(res => {
        this.project = res.data || {}
      })
    },
    handleBack() {
      this.$router.push('/project/list')
    },
    handleViewSprints() {
      this.$router.push(`/project/${this.$route.params.id}/sprints`)
    },
    handleViewTasks() {
      this.$router.push(`/project/${this.$route.params.id}/tasks`)
    }
  }
}
</script>

<style scoped>
</style>
