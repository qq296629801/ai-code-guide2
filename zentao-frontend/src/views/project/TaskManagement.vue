<template>
  <div class="task-management">
    <div class="search-area">
      <el-form :inline="true" :model="searchForm">
        <el-form-item label="迭代">
          <el-select v-model="searchForm.sprintId" placeholder="请选择迭代" clearable>
            <el-option
              v-for="sprint in sprintList"
              :key="sprint.id"
              :label="sprint.name"
              :value="sprint.id"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="状态">
          <el-select v-model="searchForm.status" placeholder="请选择状态" clearable>
            <el-option label="未开始" value="notStarted" />
            <el-option label="进行中" value="inProgress" />
            <el-option label="已完成" value="completed" />
            <el-option label="已取消" value="cancelled" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" icon="el-icon-search" @click="handleSearch">搜索</el-button>
          <el-button icon="el-icon-refresh" @click="handleReset">重置</el-button>
          <el-button icon="el-icon-back" @click="handleBack">返回项目</el-button>
        </el-form-item>
      </el-form>
    </div>

    <div class="table-area">
      <div style="margin-bottom: 16px;">
        <el-button type="primary" icon="el-icon-plus" @click="handleAdd">新增任务</el-button>
      </div>

      <el-table :data="tableData" v-loading="loading" border style="width: 100%">
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="name" label="任务名称" show-overflow-tooltip />
        <el-table-column prop="type" label="类型" width="100" />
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
        <el-table-column prop="assignedToName" label="指派给" width="120" />
        <el-table-column prop="estimateHours" label="预估工时" width="100" />
        <el-table-column prop="consumedHours" label="已用工时" width="100" />
        <el-table-column prop="deadline" label="截止日期" width="120" />
        <el-table-column label="操作" width="180" fixed="right">
          <template slot-scope="scope">
            <el-button size="mini" type="primary" @click="handleEdit(scope.row)">编辑</el-button>
            <el-button size="mini" type="danger" @click="handleDelete(scope.row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>

      <div class="pagination-area">
        <el-pagination
          background
          layout="total, prev, pager, next, jumper"
          :total="total"
          :page-size="pageSize"
          :current-page="pageNum"
          @current-change="handlePageChange"
        />
      </div>
    </div>

    <el-dialog :title="dialogTitle" :visible.sync="dialogVisible" width="700px">
      <el-form ref="formRef" :model="form" :rules="formRules" label-width="100px">
        <el-form-item label="任务名称" prop="name">
          <el-input v-model="form.name" placeholder="请输入任务名称" />
        </el-form-item>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="类型" prop="type">
              <el-select v-model="form.type" placeholder="请选择类型">
                <el-option label="开发" value="development" />
                <el-option label="设计" value="design" />
                <el-option label="测试" value="test" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="优先级" prop="priority">
              <el-select v-model="form.priority" placeholder="请选择优先级">
                <el-option label="P0" value="P0" />
                <el-option label="P1" value="P1" />
                <el-option label="P2" value="P2" />
                <el-option label="P3" value="P3" />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="状态" prop="status">
              <el-select v-model="form.status" placeholder="请选择状态">
                <el-option label="未开始" value="notStarted" />
                <el-option label="进行中" value="inProgress" />
                <el-option label="已完成" value="completed" />
                <el-option label="已取消" value="cancelled" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="迭代" prop="sprintId">
              <el-select v-model="form.sprintId" placeholder="请选择迭代" clearable>
                <el-option
                  v-for="sprint in sprintList"
                  :key="sprint.id"
                  :label="sprint.name"
                  :value="sprint.id"
                />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="指派给" prop="assignedTo">
              <user-select v-model="form.assignedTo" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="截止日期" prop="deadline">
              <el-date-picker v-model="form.deadline" type="date" value-format="yyyy-MM-dd" placeholder="选择截止日期" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="预估工时" prop="estimateHours">
              <el-input-number v-model="form.estimateHours" :min="0" :precision="1" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="已用工时" prop="consumedHours">
              <el-input-number v-model="form.consumedHours" :min="0" :precision="1" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-form-item label="描述" prop="description">
          <el-input v-model="form.description" type="textarea" :rows="4" placeholder="请输入描述" />
        </el-form-item>
      </el-form>
      <span slot="footer">
        <el-button @click="dialogVisible = false">取 消</el-button>
        <el-button type="primary" :loading="submitLoading" @click="handleSubmit">确 定</el-button>
      </span>
    </el-dialog>
  </div>
</template>

<script>
import { fetchTaskList, createTask, updateTask, deleteTask } from '@/api/task'
import { fetchSprintList } from '@/api/sprint'
import StatusTag from '@/components/StatusTag.vue'
import PriorityTag from '@/components/PriorityTag.vue'
import UserSelect from '@/components/UserSelect.vue'

export default {
  name: 'TaskManagement',
  components: {
    StatusTag,
    PriorityTag,
    UserSelect
  },
  data() {
    return {
      searchForm: {
        sprintId: null,
        status: ''
      },
      tableData: [],
      loading: false,
      total: 0,
      pageNum: 1,
      pageSize: 10,
      sprintList: [],
      dialogVisible: false,
      dialogTitle: '新增任务',
      isEdit: false,
      editId: null,
      submitLoading: false,
      form: {
        name: '',
        type: 'development',
        priority: 'P2',
        status: 'notStarted',
        sprintId: null,
        assignedTo: null,
        deadline: '',
        estimateHours: 0,
        consumedHours: 0,
        description: ''
      },
      formRules: {
        name: [{ required: true, message: '请输入任务名称', trigger: 'blur' }]
      }
    }
  },
  computed: {
    projectId() {
      return this.$route.params.id
    }
  },
  created() {
    this.fetchSprints()
    this.fetchList()
  },
  methods: {
    fetchSprints() {
      fetchSprintList(this.projectId).then(res => {
        this.sprintList = res.data || []
      })
    },
    fetchList() {
      this.loading = true
      const params = {
        projectId: this.projectId,
        pageNum: this.pageNum,
        pageSize: this.pageSize,
        ...this.searchForm
      }
      fetchTaskList(params).then(res => {
        const data = res.data || {}
        this.tableData = data.list || []
        this.total = data.total || 0
      }).finally(() => {
        this.loading = false
      })
    },
    handleSearch() {
      this.pageNum = 1
      this.fetchList()
    },
    handleReset() {
      this.searchForm = { sprintId: null, status: '' }
      this.pageNum = 1
      this.fetchList()
    },
    handlePageChange(page) {
      this.pageNum = page
      this.fetchList()
    },
    handleBack() {
      this.$router.push('/project/list')
    },
    handleAdd() {
      this.dialogTitle = '新增任务'
      this.isEdit = false
      this.editId = null
      this.form = {
        name: '', type: 'development', priority: 'P2', status: 'notStarted',
        sprintId: null, assignedTo: null, deadline: '', estimateHours: 0, consumedHours: 0, description: ''
      }
      this.dialogVisible = true
      this.$nextTick(() => {
        this.$refs.formRef && this.$refs.formRef.clearValidate()
      })
    },
    handleEdit(row) {
      this.dialogTitle = '编辑任务'
      this.isEdit = true
      this.editId = row.id
      this.form = {
        name: row.name,
        type: row.type,
        priority: row.priority,
        status: row.status,
        sprintId: row.sprintId,
        assignedTo: row.assignedTo,
        deadline: row.deadline,
        estimateHours: row.estimateHours,
        consumedHours: row.consumedHours,
        description: row.description
      }
      this.dialogVisible = true
    },
    handleSubmit() {
      this.$refs.formRef.validate(valid => {
        if (!valid) {
          return
        }
        this.submitLoading = true
        const data = { ...this.form, projectId: parseInt(this.projectId) }
        const request = this.isEdit
          ? updateTask(this.editId, data)
          : createTask(data)

        request.then(() => {
          this.$message.success(this.isEdit ? '更新成功' : '创建成功')
          this.dialogVisible = false
          this.fetchList()
        }).finally(() => {
          this.submitLoading = false
        })
      })
    },
    handleDelete(row) {
      this.$confirm('确定要删除该任务吗？', '提示', { type: 'warning' }).then(() => {
        deleteTask(row.id).then(() => {
          this.$message.success('删除成功')
          this.fetchList()
        })
      }).catch(() => {})
    }
  }
}
</script>

<style scoped>
</style>
