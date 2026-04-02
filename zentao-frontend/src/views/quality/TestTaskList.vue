<template>
  <div class="test-task-list">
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
        <el-form-item label="状态">
          <el-select v-model="searchForm.status" placeholder="请选择状态" clearable>
            <el-option label="未开始" value="notStarted" />
            <el-option label="进行中" value="inProgress" />
            <el-option label="已完成" value="completed" />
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
        <el-button type="primary" icon="el-icon-plus" @click="handleAdd">新增测试任务</el-button>
      </div>

      <el-table :data="tableData" border style="width: 100%">
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="name" label="任务名称" show-overflow-tooltip />
        <el-table-column prop="productName" label="所属产品" width="120" show-overflow-tooltip />
        <el-table-column prop="status" label="状态" width="100" align="center">
          <template slot-scope="scope">
            <status-tag :value="scope.row.status" />
          </template>
        </el-table-column>
        <el-table-column prop="assignedToName" label="负责人" width="120" />
        <el-table-column prop="startDate" label="开始日期" width="120" />
        <el-table-column prop="endDate" label="结束日期" width="120" />
        <el-table-column label="操作" width="180" fixed="right">
          <template slot-scope="scope">
            <el-button size="mini" type="primary" @click="handleEdit(scope.row)">编辑</el-button>
            <el-button size="mini" type="danger" @click="handleDelete(scope.row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </div>

    <el-dialog :title="dialogTitle" :visible.sync="dialogVisible" width="600px">
      <el-form ref="formRef" :model="form" :rules="formRules" label-width="100px">
        <el-form-item label="任务名称" prop="name">
          <el-input v-model="form.name" placeholder="请输入任务名称" />
        </el-form-item>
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
        <el-form-item label="负责人" prop="assignedTo">
          <user-select v-model="form.assignedTo" />
        </el-form-item>
        <el-form-item label="开始日期" prop="startDate">
          <el-date-picker v-model="form.startDate" type="date" value-format="yyyy-MM-dd" placeholder="选择开始日期" />
        </el-form-item>
        <el-form-item label="结束日期" prop="endDate">
          <el-date-picker v-model="form.endDate" type="date" value-format="yyyy-MM-dd" placeholder="选择结束日期" />
        </el-form-item>
        <el-form-item label="描述" prop="description">
          <el-input v-model="form.description" type="textarea" :rows="3" placeholder="请输入描述" />
        </el-form-item>
      </el-form>
      <span slot="footer">
        <el-button @click="dialogVisible = false">取 消</el-button>
        <el-button type="primary" @click="handleSubmit">确 定</el-button>
      </span>
    </el-dialog>
  </div>
</template>

<script>
import { fetchAllProducts } from '@/api/product'
import StatusTag from '@/components/StatusTag.vue'
import UserSelect from '@/components/UserSelect.vue'

export default {
  name: 'TestTaskList',
  components: {
    StatusTag,
    UserSelect
  },
  data() {
    return {
      searchForm: {
        productId: null,
        status: ''
      },
      tableData: [],
      productList: [],
      dialogVisible: false,
      dialogTitle: '新增测试任务',
      isEdit: false,
      editIndex: -1,
      form: {
        name: '',
        productId: null,
        assignedTo: null,
        startDate: '',
        endDate: '',
        description: ''
      },
      formRules: {
        name: [{ required: true, message: '请输入任务名称', trigger: 'blur' }]
      }
    }
  },
  created() {
    this.fetchProducts()
  },
  methods: {
    fetchProducts() {
      fetchAllProducts().then(res => {
        this.productList = res.data || []
      })
    },
    handleSearch() {
      this.$message.info('测试任务搜索功能')
    },
    handleReset() {
      this.searchForm = { productId: null, status: '' }
    },
    handleAdd() {
      this.dialogTitle = '新增测试任务'
      this.isEdit = false
      this.form = { name: '', productId: null, assignedTo: null, startDate: '', endDate: '', description: '' }
      this.dialogVisible = true
      this.$nextTick(() => {
        this.$refs.formRef && this.$refs.formRef.clearValidate()
      })
    },
    handleEdit(row) {
      this.dialogTitle = '编辑测试任务'
      this.isEdit = true
      this.editIndex = this.tableData.findIndex(t => t.id === row.id)
      this.form = { ...row }
      this.dialogVisible = true
    },
    handleSubmit() {
      this.$refs.formRef.validate(valid => {
        if (!valid) {
          return
        }
        if (this.isEdit) {
          this.$set(this.tableData, this.editIndex, { ...this.form })
          this.$message.success('更新成功')
        } else {
          const maxId = Math.max(...this.tableData.map(t => t.id), 0)
          this.tableData.push({ ...this.form, id: maxId + 1, status: 'notStarted' })
          this.$message.success('创建成功')
        }
        this.dialogVisible = false
      })
    },
    handleDelete(row) {
      this.$confirm('确定要删除该测试任务吗？', '提示', { type: 'warning' }).then(() => {
        const index = this.tableData.findIndex(t => t.id === row.id)
        if (index > -1) {
          this.tableData.splice(index, 1)
          this.$message.success('删除成功')
        }
      }).catch(() => {})
    }
  }
}
</script>

<style scoped>
</style>
