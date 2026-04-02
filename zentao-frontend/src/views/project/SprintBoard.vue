<template>
  <div class="sprint-board">
    <div class="search-area">
      <el-form :inline="true">
        <el-form-item label="迭代">
          <el-select v-model="selectedSprintId" placeholder="请选择迭代" clearable @change="handleSprintChange">
            <el-option
              v-for="sprint in sprintList"
              :key="sprint.id"
              :label="sprint.name"
              :value="sprint.id"
            />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" icon="el-icon-plus" @click="handleAddSprint">新增迭代</el-button>
          <el-button icon="el-icon-back" @click="handleBack">返回项目</el-button>
        </el-form-item>
      </el-form>
    </div>

    <div class="board-container" v-if="selectedSprintId">
      <el-row :gutter="16">
        <el-col :span="8">
          <div class="board-column">
            <div class="column-header" style="background-color: #909399;">未开始</div>
            <div class="column-body">
              <div
                v-for="task in notStartedTasks"
                :key="task.id"
                class="task-card"
              >
                <div class="task-card-title">{{ task.name }}</div>
                <div class="task-card-info">
                  <span>{{ task.assignedToName || '未指派' }}</span>
                  <priority-tag :value="task.priority" />
                </div>
              </div>
              <el-empty v-if="notStartedTasks.length === 0" description="暂无任务" :image-size="60" />
            </div>
          </div>
        </el-col>
        <el-col :span="8">
          <div class="board-column">
            <div class="column-header" style="background-color: #409EFF;">进行中</div>
            <div class="column-body">
              <div
                v-for="task in inProgressTasks"
                :key="task.id"
                class="task-card"
              >
                <div class="task-card-title">{{ task.name }}</div>
                <div class="task-card-info">
                  <span>{{ task.assignedToName || '未指派' }}</span>
                  <priority-tag :value="task.priority" />
                </div>
              </div>
              <el-empty v-if="inProgressTasks.length === 0" description="暂无任务" :image-size="60" />
            </div>
          </div>
        </el-col>
        <el-col :span="8">
          <div class="board-column">
            <div class="column-header" style="background-color: #67C23A;">已完成</div>
            <div class="column-body">
              <div
                v-for="task in completedTasks"
                :key="task.id"
                class="task-card"
              >
                <div class="task-card-title">{{ task.name }}</div>
                <div class="task-card-info">
                  <span>{{ task.assignedToName || '未指派' }}</span>
                  <priority-tag :value="task.priority" />
                </div>
              </div>
              <el-empty v-if="completedTasks.length === 0" description="暂无任务" :image-size="60" />
            </div>
          </div>
        </el-col>
      </el-row>
    </div>

    <el-empty v-else description="请选择一个迭代查看看板" />

    <el-dialog title="新增迭代" :visible.sync="sprintDialogVisible" width="600px">
      <el-form ref="sprintFormRef" :model="sprintForm" :rules="sprintFormRules" label-width="100px">
        <el-form-item label="迭代名称" prop="name">
          <el-input v-model="sprintForm.name" placeholder="请输入迭代名称" />
        </el-form-item>
        <el-form-item label="迭代目标" prop="goal">
          <el-input v-model="sprintForm.goal" type="textarea" :rows="3" placeholder="请输入迭代目标" />
        </el-form-item>
        <el-form-item label="开始日期" prop="startDate">
          <el-date-picker v-model="sprintForm.startDate" type="date" value-format="yyyy-MM-dd" placeholder="选择开始日期" />
        </el-form-item>
        <el-form-item label="结束日期" prop="endDate">
          <el-date-picker v-model="sprintForm.endDate" type="date" value-format="yyyy-MM-dd" placeholder="选择结束日期" />
        </el-form-item>
      </el-form>
      <span slot="footer">
        <el-button @click="sprintDialogVisible = false">取 消</el-button>
        <el-button type="primary" :loading="submitLoading" @click="handleSubmitSprint">确 定</el-button>
      </span>
    </el-dialog>
  </div>
</template>

<script>
import { fetchSprintList, createSprint } from '@/api/sprint'
import { fetchBoardTasks } from '@/api/task'
import PriorityTag from '@/components/PriorityTag.vue'

export default {
  name: 'SprintBoard',
  components: {
    PriorityTag
  },
  data() {
    return {
      sprintList: [],
      selectedSprintId: null,
      boardTasks: [],
      sprintDialogVisible: false,
      submitLoading: false,
      sprintForm: {
        name: '',
        goal: '',
        startDate: '',
        endDate: ''
      },
      sprintFormRules: {
        name: [{ required: true, message: '请输入迭代名称', trigger: 'blur' }]
      }
    }
  },
  computed: {
    projectId() {
      return this.$route.params.id
    },
    notStartedTasks() {
      return this.boardTasks.filter(t => t.status === 'notStarted')
    },
    inProgressTasks() {
      return this.boardTasks.filter(t => t.status === 'inProgress')
    },
    completedTasks() {
      return this.boardTasks.filter(t => t.status === 'completed')
    }
  },
  created() {
    this.fetchSprints()
  },
  methods: {
    fetchSprints() {
      fetchSprintList(this.projectId).then(res => {
        this.sprintList = res.data || []
        if (this.sprintList.length > 0 && !this.selectedSprintId) {
          this.selectedSprintId = this.sprintList[0].id
          this.fetchBoardData()
        }
      })
    },
    handleSprintChange() {
      if (this.selectedSprintId) {
        this.fetchBoardData()
      } else {
        this.boardTasks = []
      }
    },
    fetchBoardData() {
      fetchBoardTasks(this.selectedSprintId).then(res => {
        this.boardTasks = res.data || []
      })
    },
    handleAddSprint() {
      this.sprintForm = { name: '', goal: '', startDate: '', endDate: '' }
      this.sprintDialogVisible = true
      this.$nextTick(() => {
        this.$refs.sprintFormRef && this.$refs.sprintFormRef.clearValidate()
      })
    },
    handleSubmitSprint() {
      this.$refs.sprintFormRef.validate(valid => {
        if (!valid) {
          return
        }
        this.submitLoading = true
        const data = { ...this.sprintForm, projectId: parseInt(this.projectId) }
        createSprint(data).then(() => {
          this.$message.success('创建成功')
          this.sprintDialogVisible = false
          this.fetchSprints()
        }).finally(() => {
          this.submitLoading = false
        })
      })
    },
    handleBack() {
      this.$router.push('/project/list')
    }
  }
}
</script>

<style scoped>
.board-container {
  margin-top: 0;
}

.board-column {
  background: #f5f7fa;
  border-radius: 4px;
  min-height: 500px;
}

.column-header {
  padding: 12px 16px;
  color: #fff;
  font-weight: bold;
  border-radius: 4px 4px 0 0;
  text-align: center;
}

.column-body {
  padding: 12px;
}

.task-card {
  background: #fff;
  border-radius: 4px;
  padding: 12px;
  margin-bottom: 8px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
  cursor: pointer;
}

.task-card:hover {
  box-shadow: 0 2px 6px rgba(0, 0, 0, 0.15);
}

.task-card-title {
  font-size: 14px;
  color: #303133;
  margin-bottom: 8px;
}

.task-card-info {
  display: flex;
  justify-content: space-between;
  align-items: center;
  font-size: 12px;
  color: #909399;
}
</style>
