<template>
  <div class="document-management">
    <div class="search-area">
      <el-form :inline="true" :model="searchForm">
        <el-form-item label="标题">
          <el-input v-model="searchForm.title" placeholder="请输入标题" clearable />
        </el-form-item>
        <el-form-item label="类型">
          <el-select v-model="searchForm.type" placeholder="请选择类型" clearable>
            <el-option label="需求文档" value="requirement" />
            <el-option label="设计文档" value="design" />
            <el-option label="接口文档" value="api" />
            <el-option label="使用手册" value="manual" />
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
        <el-button type="primary" icon="el-icon-plus" @click="handleAdd">新增文档</el-button>
      </div>

      <el-table :data="tableData" v-loading="loading" border style="width: 100%">
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="title" label="文档标题" show-overflow-tooltip />
        <el-table-column prop="type" label="类型" width="120">
          <template slot-scope="scope">
            {{ getTypeLabel(scope.row.type) }}
          </template>
        </el-table-column>
        <el-table-column prop="createdBy" label="创建人" width="120" />
        <el-table-column prop="createTime" label="创建时间" width="180" />
        <el-table-column prop="updateTime" label="更新时间" width="180" />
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

    <el-dialog :title="dialogTitle" :visible.sync="dialogVisible" width="800px">
      <el-form ref="formRef" :model="form" :rules="formRules" label-width="100px">
        <el-form-item label="文档标题" prop="title">
          <el-input v-model="form.title" placeholder="请输入文档标题" />
        </el-form-item>
        <el-form-item label="类型" prop="type">
          <el-select v-model="form.type" placeholder="请选择类型">
            <el-option label="需求文档" value="requirement" />
            <el-option label="设计文档" value="design" />
            <el-option label="接口文档" value="api" />
            <el-option label="使用手册" value="manual" />
          </el-select>
        </el-form-item>
        <el-form-item label="文档内容" prop="content">
          <el-input v-model="form.content" type="textarea" :rows="12" placeholder="请输入文档内容" />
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
import { fetchDocumentList, createDocument, updateDocument, deleteDocument } from '@/api/document'

export default {
  name: 'DocumentManagement',
  data() {
    return {
      searchForm: {
        title: '',
        type: ''
      },
      tableData: [],
      loading: false,
      total: 0,
      pageNum: 1,
      pageSize: 10,
      dialogVisible: false,
      dialogTitle: '新增文档',
      isEdit: false,
      editId: null,
      submitLoading: false,
      form: {
        title: '',
        type: 'requirement',
        content: ''
      },
      formRules: {
        title: [{ required: true, message: '请输入文档标题', trigger: 'blur' }]
      }
    }
  },
  created() {
    this.fetchList()
  },
  methods: {
    fetchList() {
      this.loading = true
      const params = {
        pageNum: this.pageNum,
        pageSize: this.pageSize,
        ...this.searchForm
      }
      fetchDocumentList(params).then(res => {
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
      this.searchForm = { title: '', type: '' }
      this.pageNum = 1
      this.fetchList()
    },
    handlePageChange(page) {
      this.pageNum = page
      this.fetchList()
    },
    handleAdd() {
      this.dialogTitle = '新增文档'
      this.isEdit = false
      this.editId = null
      this.form = { title: '', type: 'requirement', content: '' }
      this.dialogVisible = true
      this.$nextTick(() => {
        this.$refs.formRef && this.$refs.formRef.clearValidate()
      })
    },
    handleEdit(row) {
      this.dialogTitle = '编辑文档'
      this.isEdit = true
      this.editId = row.id
      this.form = {
        title: row.title,
        type: row.type,
        content: row.content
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
          ? updateDocument(this.editId, this.form)
          : createDocument(this.form)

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
      this.$confirm('确定要删除该文档吗？', '提示', { type: 'warning' }).then(() => {
        deleteDocument(row.id).then(() => {
          this.$message.success('删除成功')
          this.fetchList()
        })
      }).catch(() => {})
    },
    getTypeLabel(type) {
      const map = { requirement: '需求文档', design: '设计文档', api: '接口文档', manual: '使用手册' }
      return map[type] || type
    }
  }
}
</script>

<style scoped>
</style>
