<template>
  <div class="story-management">
    <div class="search-area">
      <el-form :inline="true" :model="searchForm">
        <el-form-item label="优先级">
          <el-select v-model="searchForm.priority" placeholder="请选择优先级" clearable>
            <el-option label="P0" value="P0" />
            <el-option label="P1" value="P1" />
            <el-option label="P2" value="P2" />
            <el-option label="P3" value="P3" />
          </el-select>
        </el-form-item>
        <el-form-item label="状态">
          <el-select v-model="searchForm.status" placeholder="请选择状态" clearable>
            <el-option label="草稿" value="draft" />
            <el-option label="激活" value="active" />
            <el-option label="已关闭" value="closed" />
            <el-option label="已解决" value="resolved" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" icon="el-icon-search" @click="handleSearch">搜索</el-button>
          <el-button icon="el-icon-refresh" @click="handleReset">重置</el-button>
          <el-button icon="el-icon-back" @click="handleBack">返回产品</el-button>
        </el-form-item>
      </el-form>
    </div>

    <div class="table-area">
      <div style="margin-bottom: 16px;">
        <el-button type="primary" icon="el-icon-plus" @click="handleAdd">新增需求</el-button>
      </div>

      <el-table :data="tableData" v-loading="loading" border style="width: 100%">
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="title" label="需求标题" show-overflow-tooltip />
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
        <el-table-column prop="createdByName" label="创建人" width="120" />
        <el-table-column prop="createTime" label="创建时间" width="180" />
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
        <el-form-item label="需求标题" prop="title">
          <el-input v-model="form.title" placeholder="请输入需求标题" />
        </el-form-item>
        <el-form-item label="优先级" prop="priority">
          <el-select v-model="form.priority" placeholder="请选择优先级">
            <el-option label="P0" value="P0" />
            <el-option label="P1" value="P1" />
            <el-option label="P2" value="P2" />
            <el-option label="P3" value="P3" />
          </el-select>
        </el-form-item>
        <el-form-item label="状态" prop="status">
          <el-select v-model="form.status" placeholder="请选择状态">
            <el-option label="草稿" value="draft" />
            <el-option label="激活" value="active" />
            <el-option label="已关闭" value="closed" />
            <el-option label="已解决" value="resolved" />
          </el-select>
        </el-form-item>
        <el-form-item label="指派给" prop="assignedTo">
          <user-select v-model="form.assignedTo" />
        </el-form-item>
        <el-form-item label="预估工时" prop="estimateHours">
          <el-input-number v-model="form.estimateHours" :min="0" :precision="1" />
        </el-form-item>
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
import { fetchStoryList, createStory, updateStory, deleteStory } from '@/api/story'
import StatusTag from '@/components/StatusTag.vue'
import PriorityTag from '@/components/PriorityTag.vue'
import UserSelect from '@/components/UserSelect.vue'

export default {
  name: 'StoryManagement',
  components: {
    StatusTag,
    PriorityTag,
    UserSelect
  },
  data() {
    return {
      searchForm: {
        priority: '',
        status: ''
      },
      tableData: [],
      loading: false,
      total: 0,
      pageNum: 1,
      pageSize: 10,
      dialogVisible: false,
      dialogTitle: '新增需求',
      isEdit: false,
      editId: null,
      submitLoading: false,
      form: {
        title: '',
        priority: 'P2',
        status: 'draft',
        assignedTo: null,
        estimateHours: 0,
        description: ''
      },
      formRules: {
        title: [{ required: true, message: '请输入需求标题', trigger: 'blur' }]
      }
    }
  },
  computed: {
    productId() {
      return this.$route.params.id
    }
  },
  created() {
    this.fetchList()
  },
  methods: {
    fetchList() {
      this.loading = true
      const params = {
        productId: this.productId,
        pageNum: this.pageNum,
        pageSize: this.pageSize,
        ...this.searchForm
      }
      fetchStoryList(params).then(res => {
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
      this.searchForm = { priority: '', status: '' }
      this.pageNum = 1
      this.fetchList()
    },
    handlePageChange(page) {
      this.pageNum = page
      this.fetchList()
    },
    handleBack() {
      this.$router.push('/product/list')
    },
    handleAdd() {
      this.dialogTitle = '新增需求'
      this.isEdit = false
      this.editId = null
      this.form = { title: '', priority: 'P2', status: 'draft', assignedTo: null, estimateHours: 0, description: '' }
      this.dialogVisible = true
      this.$nextTick(() => {
        this.$refs.formRef && this.$refs.formRef.clearValidate()
      })
    },
    handleEdit(row) {
      this.dialogTitle = '编辑需求'
      this.isEdit = true
      this.editId = row.id
      this.form = {
        title: row.title,
        priority: row.priority,
        status: row.status,
        assignedTo: row.assignedTo,
        estimateHours: row.estimateHours,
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
        const data = { ...this.form, productId: parseInt(this.productId) }
        const request = this.isEdit
          ? updateStory(this.editId, data)
          : createStory(data)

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
      this.$confirm('确定要删除该需求吗？', '提示', { type: 'warning' }).then(() => {
        deleteStory(row.id).then(() => {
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
