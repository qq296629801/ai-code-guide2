<template>
  <div class="bug-management">
    <div class="search-area">
      <el-form :inline="true" :model="searchForm">
        <el-form-item label="产品">
          <el-select v-model="searchForm.productId" placeholder="请选择产品" clearable>
            <el-option
              v-for="product in productList"
              :key="product.id"
              :label="product.name"
              :value="product.id"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="严重程度">
          <el-select v-model="searchForm.severity" placeholder="请选择严重程度" clearable>
            <el-option label="致命" value="fatal" />
            <el-option label="严重" value="serious" />
            <el-option label="一般" value="normal" />
            <el-option label="轻微" value="minor" />
          </el-select>
        </el-form-item>
        <el-form-item label="状态">
          <el-select v-model="searchForm.status" placeholder="请选择状态" clearable>
            <el-option label="激活" value="active" />
            <el-option label="已确认" value="confirmed" />
            <el-option label="已解决" value="resolved" />
            <el-option label="已关闭" value="closed" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" icon="el-icon-search" @click="handleSearch">搜索</el-button>
          <el-button icon="el-icon-refresh" @click="handleReset">重置</el-button>
        </el-form-item>
      </el-form>
    </div>

    <div class="table-area">
      <div style="margin-bottom: 16px;">
        <el-button type="primary" icon="el-icon-plus" @click="handleAdd">新增Bug</el-button>
      </div>

      <el-table :data="tableData" v-loading="loading" border style="width: 100%">
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="title" label="Bug标题" show-overflow-tooltip />
        <el-table-column prop="productName" label="所属产品" width="120" show-overflow-tooltip />
        <el-table-column prop="severity" label="严重程度" width="100" align="center">
          <template slot-scope="scope">
            <el-tag :type="getSeverityType(scope.row.severity)" size="small">
              {{ getSeverityLabel(scope.row.severity) }}
            </el-tag>
          </template>
        </el-table-column>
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
        <el-table-column prop="createdByName" label="创建人" width="120" />
        <el-table-column prop="createTime" label="创建时间" width="180" />
        <el-table-column label="操作" width="260" fixed="right">
          <template slot-scope="scope">
            <el-button size="mini" type="primary" @click="handleEdit(scope.row)">编辑</el-button>
            <el-button
              v-if="scope.row.status === 'active' || scope.row.status === 'confirmed'"
              size="mini"
              type="success"
              @click="handleResolve(scope.row)"
            >解决</el-button>
            <el-button
              v-if="scope.row.status === 'resolved'"
              size="mini"
              type="warning"
              @click="handleClose(scope.row)"
            >关闭</el-button>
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
        <el-form-item label="Bug标题" prop="title">
          <el-input v-model="form.title" placeholder="请输入Bug标题" />
        </el-form-item>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="所属产品" prop="productId">
              <el-select v-model="form.productId" placeholder="请选择产品" clearable>
                <el-option
                  v-for="product in productList"
                  :key="product.id"
                  :label="product.name"
                  :value="product.id"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="所属项目" prop="projectId">
              <el-select v-model="form.projectId" placeholder="请选择项目" clearable>
                <el-option
                  v-for="project in projectList"
                  :key="project.id"
                  :label="project.name"
                  :value="project.id"
                />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="严重程度" prop="severity">
              <el-select v-model="form.severity" placeholder="请选择严重程度">
                <el-option label="致命" value="fatal" />
                <el-option label="严重" value="serious" />
                <el-option label="一般" value="normal" />
                <el-option label="轻微" value="minor" />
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
        <el-form-item label="指派给" prop="assignedTo">
          <user-select v-model="form.assignedTo" />
        </el-form-item>
        <el-form-item label="重现步骤" prop="stepsToReproduce">
          <el-input v-model="form.stepsToReproduce" type="textarea" :rows="3" placeholder="请输入重现步骤" />
        </el-form-item>
        <el-form-item label="描述" prop="description">
          <el-input v-model="form.description" type="textarea" :rows="3" placeholder="请输入Bug描述" />
        </el-form-item>
      </el-form>
      <span slot="footer">
        <el-button @click="dialogVisible = false">取 消</el-button>
        <el-button type="primary" :loading="submitLoading" @click="handleSubmit">确 定</el-button>
      </span>
    </el-dialog>

    <el-dialog title="解决Bug" :visible.sync="resolveDialogVisible" width="500px">
      <el-form label-width="100px">
        <el-form-item label="解决方案">
          <el-input v-model="resolution" type="textarea" :rows="4" placeholder="请输入解决方案" />
        </el-form-item>
      </el-form>
      <span slot="footer">
        <el-button @click="resolveDialogVisible = false">取 消</el-button>
        <el-button type="primary" :loading="resolveLoading" @click="handleSubmitResolve">确 定</el-button>
      </span>
    </el-dialog>
  </div>
</template>

<script>
import { fetchBugList, createBug, updateBug, resolveBug, closeBug, deleteBug } from '@/api/bug'
import { fetchAllProducts } from '@/api/product'
import { fetchAllProjects } from '@/api/project'
import StatusTag from '@/components/StatusTag.vue'
import PriorityTag from '@/components/PriorityTag.vue'
import UserSelect from '@/components/UserSelect.vue'

export default {
  name: 'BugManagement',
  components: {
    StatusTag,
    PriorityTag,
    UserSelect
  },
  data() {
    return {
      searchForm: {
        productId: null,
        severity: '',
        status: ''
      },
      tableData: [],
      loading: false,
      total: 0,
      pageNum: 1,
      pageSize: 10,
      productList: [],
      projectList: [],
      dialogVisible: false,
      dialogTitle: '新增Bug',
      isEdit: false,
      editId: null,
      submitLoading: false,
      form: {
        title: '',
        productId: null,
        projectId: null,
        severity: 'normal',
        priority: 'P2',
        assignedTo: null,
        stepsToReproduce: '',
        description: ''
      },
      formRules: {
        title: [{ required: true, message: '请输入Bug标题', trigger: 'blur' }]
      },
      resolveDialogVisible: false,
      resolveLoading: false,
      resolveBugId: null,
      resolution: ''
    }
  },
  created() {
    this.fetchProducts()
    this.fetchProjects()
    this.fetchList()
  },
  methods: {
    fetchProducts() {
      fetchAllProducts().then(res => {
        this.productList = res.data || []
      })
    },
    fetchProjects() {
      fetchAllProjects().then(res => {
        this.projectList = res.data || []
      })
    },
    fetchList() {
      this.loading = true
      const params = {
        pageNum: this.pageNum,
        pageSize: this.pageSize,
        ...this.searchForm
      }
      fetchBugList(params).then(res => {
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
      this.searchForm = { productId: null, severity: '', status: '' }
      this.pageNum = 1
      this.fetchList()
    },
    handlePageChange(page) {
      this.pageNum = page
      this.fetchList()
    },
    handleAdd() {
      this.dialogTitle = '新增Bug'
      this.isEdit = false
      this.editId = null
      this.form = {
        title: '', productId: null, projectId: null, severity: 'normal',
        priority: 'P2', assignedTo: null, stepsToReproduce: '', description: ''
      }
      this.dialogVisible = true
      this.$nextTick(() => {
        this.$refs.formRef && this.$refs.formRef.clearValidate()
      })
    },
    handleEdit(row) {
      this.dialogTitle = '编辑Bug'
      this.isEdit = true
      this.editId = row.id
      this.form = {
        title: row.title,
        productId: row.productId,
        projectId: row.projectId,
        severity: row.severity,
        priority: row.priority,
        assignedTo: row.assignedTo,
        stepsToReproduce: row.stepsToReproduce,
        description: row.description,
        status: row.status
      }
      this.dialogVisible = true
    },
    handleSubmit() {
      this.$refs.formRef.validate(valid => {
        if (!valid) {
          return
        }
        this.submitLoading = true
        const request = this.isEdit
          ? updateBug(this.editId, this.form)
          : createBug(this.form)

        request.then(() => {
          this.$message.success(this.isEdit ? '更新成功' : '创建成功')
          this.dialogVisible = false
          this.fetchList()
        }).finally(() => {
          this.submitLoading = false
        })
      })
    },
    handleResolve(row) {
      this.resolveBugId = row.id
      this.resolution = ''
      this.resolveDialogVisible = true
    },
    handleSubmitResolve() {
      this.resolveLoading = true
      resolveBug(this.resolveBugId, this.resolution).then(() => {
        this.$message.success('Bug已解决')
        this.resolveDialogVisible = false
        this.fetchList()
      }).finally(() => {
        this.resolveLoading = false
      })
    },
    handleClose(row) {
      this.$confirm('确定要关闭该Bug吗？', '提示', { type: 'warning' }).then(() => {
        closeBug(row.id).then(() => {
          this.$message.success('Bug已关闭')
          this.fetchList()
        })
      }).catch(() => {})
    },
    handleDelete(row) {
      this.$confirm('确定要删除该Bug吗？', '提示', { type: 'warning' }).then(() => {
        deleteBug(row.id).then(() => {
          this.$message.success('删除成功')
          this.fetchList()
        })
      }).catch(() => {})
    },
    getSeverityType(severity) {
      const map = { fatal: 'danger', serious: 'warning', normal: '', minor: 'info' }
      return map[severity] || 'info'
    },
    getSeverityLabel(severity) {
      const map = { fatal: '致命', serious: '严重', normal: '一般', minor: '轻微' }
      return map[severity] || severity
    }
  }
}
</script>

<style scoped>
</style>
