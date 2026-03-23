---
name: vue2-frontend
description: Vue2 前端开发技能，支持 Vue2 + Element UI 和 IIDP 平台前端 JSON 写法。在编写前端代码时，根据项目使用的技术栈选择正确的组件写法。适用于 Vue2 项目开发、页面组件、表单处理、API 调用等场景。
---

# Vue2 前端开发规范

## 技术栈识别

在生成代码前，首先确认项目使用的前端框架：

1. **标准 Vue2 + Element UI**：使用标准 Vue2 Options API 和 Element UI 组件
2. **IIDP 平台前端**：使用 IIDP 平台 JSON 配置写法

## Vue2 + Element UI 项目规范

### 项目结构

```
src/
├── api/              # API 接口定义
├── assets/           # 静态资源（图片、样式等）
├── components/       # 公共组件
├── router/           # 路由配置
├── store/            # Vuex 状态管理
├── utils/            # 工具函数
├── views/            # 页面组件
└── App.vue           # 根组件
```

### 组件定义规范

```vue
<template>
  <div class="user-management">
    <!-- 搜索区域 -->
    <el-card class="search-card">
      <el-form :model="searchForm" inline size="small">
        <el-form-item label="用户名">
          <el-input v-model="searchForm.username" placeholder="请输入用户名" clearable />
        </el-form-item>
        <el-form-item label="状态">
          <el-select v-model="searchForm.status" placeholder="请选择状态" clearable>
            <el-option label="启用" :value="1" />
            <el-option label="禁用" :value="0" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleSearch">查询</el-button>
          <el-button @click="handleReset">重置</el-button>
        </el-form-item>
      </el-form>
    </el-card>

    <!-- 表格区域 -->
    <el-card class="table-card">
      <div class="toolbar">
        <el-button type="primary" size="small" @click="handleAdd">新增</el-button>
      </div>
      <el-table :data="tableData" v-loading="loading" border>
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="username" label="用户名" min-width="120" />
        <el-table-column prop="email" label="邮箱" min-width="180" />
        <el-table-column prop="status" label="状态" width="100">
          <template slot-scope="scope">
            <el-tag :type="scope.row.status === 1 ? 'success' : 'danger'">
              {{ scope.row.status === 1 ? '启用' : '禁用' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="创建时间" width="180" />
        <el-table-column label="操作" width="200" fixed="right">
          <template slot-scope="scope">
            <el-button type="text" size="small" @click="handleEdit(scope.row)">编辑</el-button>
            <el-button type="text" size="small" @click="handleDelete(scope.row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
      <el-pagination
        @size-change="handleSizeChange"
        @current-change="handleCurrentChange"
        :current-page="pagination.pageNum"
        :page-sizes="[10, 20, 50, 100]"
        :page-size="pagination.pageSize"
        :total="pagination.total"
        layout="total, sizes, prev, pager, next, jumper"
      />
    </el-card>

    <!-- 新增/编辑对话框 -->
    <el-dialog :title="dialogTitle" :visible.sync="dialogVisible" width="500px">
      <el-form :model="form" :rules="rules" ref="formRef" label-width="80px">
        <el-form-item label="用户名" prop="username">
          <el-input v-model="form.username" placeholder="请输入用户名" />
        </el-form-item>
        <el-form-item label="邮箱" prop="email">
          <el-input v-model="form.email" placeholder="请输入邮箱" />
        </el-form-item>
        <el-form-item label="状态" prop="status">
          <el-radio-group v-model="form.status">
            <el-radio :label="1">启用</el-radio>
            <el-radio :label="0">禁用</el-radio>
          </el-radio-group>
        </el-form-item>
      </el-form>
      <div slot="footer">
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSubmit" :loading="submitLoading">确定</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { getUserList, createUser, updateUser, deleteUser } from '@/api/user'

export default {
  name: 'UserManagement',
  
  data() {
    return {
      // 搜索表单
      searchForm: {
        username: '',
        status: null
      },
      
      // 表格数据
      tableData: [],
      loading: false,
      
      // 分页
      pagination: {
        pageNum: 1,
        pageSize: 10,
        total: 0
      },
      
      // 对话框
      dialogVisible: false,
      dialogTitle: '',
      submitLoading: false,
      
      // 表单
      form: {
        id: null,
        username: '',
        email: '',
        status: 1
      },
      
      // 表单验证
      rules: {
        username: [
          { required: true, message: '请输入用户名', trigger: 'blur' },
          { min: 2, max: 50, message: '长度在 2 到 50 个字符', trigger: 'blur' }
        ],
        email: [
          { required: true, message: '请输入邮箱', trigger: 'blur' },
          { type: 'email', message: '请输入正确的邮箱格式', trigger: 'blur' }
        ]
      }
    }
  },
  
  created() {
    this.fetchData()
  },
  
  methods: {
    // 获取列表数据
    async fetchData() {
      this.loading = true
      try {
        const params = {
          ...this.searchForm,
          pageNum: this.pagination.pageNum,
          pageSize: this.pagination.pageSize
        }
        const res = await getUserList(params)
        this.tableData = res.data.list || []
        this.pagination.total = res.data.total || 0
      } catch (error) {
        this.$message.error(error.message || '获取数据失败')
      } finally {
        this.loading = false
      }
    },
    
    // 搜索
    handleSearch() {
      this.pagination.pageNum = 1
      this.fetchData()
    },
    
    // 重置
    handleReset() {
      this.searchForm = {
        username: '',
        status: null
      }
      this.handleSearch()
    },
    
    // 新增
    handleAdd() {
      this.dialogTitle = '新增用户'
      this.form = { id: null, username: '', email: '', status: 1 }
      this.dialogVisible = true
      this.$nextTick(() => {
        this.$refs.formRef && this.$refs.formRef.clearValidate()
      })
    },
    
    // 编辑
    handleEdit(row) {
      this.dialogTitle = '编辑用户'
      this.form = { ...row }
      this.dialogVisible = true
      this.$nextTick(() => {
        this.$refs.formRef && this.$refs.formRef.clearValidate()
      })
    },
    
    // 删除
    handleDelete(row) {
      this.$confirm('确定要删除该用户吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(async () => {
        try {
          await deleteUser(row.id)
          this.$message.success('删除成功')
          this.fetchData()
        } catch (error) {
          this.$message.error(error.message || '删除失败')
        }
      }).catch(() => {})
    },
    
    // 提交表单
    handleSubmit() {
      this.$refs.formRef.validate(async (valid) => {
        if (!valid) return
        
        this.submitLoading = true
        try {
          if (this.form.id) {
            await updateUser(this.form.id, this.form)
            this.$message.success('更新成功')
          } else {
            await createUser(this.form)
            this.$message.success('创建成功')
          }
          this.dialogVisible = false
          this.fetchData()
        } catch (error) {
          this.$message.error(error.message || '操作失败')
        } finally {
          this.submitLoading = false
        }
      })
    },
    
    // 分页
    handleSizeChange(val) {
      this.pagination.pageSize = val
      this.fetchData()
    },
    
    handleCurrentChange(val) {
      this.pagination.pageNum = val
      this.fetchData()
    }
  }
}
</script>

<style scoped>
.user-management {
  padding: 20px;
}
.search-card {
  margin-bottom: 20px;
}
.table-card {
  margin-bottom: 20px;
}
.toolbar {
  margin-bottom: 15px;
}
</style>
```

### API 接口定义

```javascript
// src/api/user.js
import request from '@/utils/request'

// 获取用户列表
export function getUserList(params) {
  return request({
    url: '/user/list',
    method: 'get',
    params
  })
}

// 获取用户详情
export function getUserById(id) {
  return request({
    url: `/user/${id}`,
    method: 'get'
  })
}

// 创建用户
export function createUser(data) {
  return request({
    url: '/user',
    method: 'post',
    data
  })
}

// 更新用户
export function updateUser(id, data) {
  return request({
    url: `/user/${id}`,
    method: 'put',
    data
  })
}

// 删除用户
export function deleteUser(id) {
  return request({
    url: `/user/${id}`,
    method: 'delete'
  })
}
```

### 工具函数

```javascript
// src/utils/request.js
import axios from 'axios'
import { Message } from 'element-ui'

const service = axios.create({
  baseURL: process.env.VUE_APP_BASE_API,
  timeout: 30000
})

// 请求拦截器
service.interceptors.request.use(
  config => {
    const token = localStorage.getItem('token')
    if (token) {
      config.headers['Authorization'] = `Bearer ${token}`
    }
    return config
  },
  error => {
    return Promise.reject(error)
  }
)

// 响应拦截器
service.interceptors.response.use(
  response => {
    const res = response.data
    if (res.code !== 200) {
      Message.error(res.message || '请求失败')
      return Promise.reject(new Error(res.message || '请求失败'))
    }
    return res
  },
  error => {
    Message.error(error.message || '网络错误')
    return Promise.reject(error)
  }
)

export default service
```

## IIDP 平台前端规范

> 注意：IIDP 平台使用 JSON 配置式开发，以下是通用模板，具体请参考项目中的 IIDP 文档。

### IIDP 页面 JSON 配置

```javascript
// IIDP 平台页面配置示例
{
  "pageName": "用户管理",
  "pageCode": "userManagement",
  "layout": "table",
  "components": [
    {
      "type": "searchForm",
      "code": "searchForm",
      "fields": [
        {
          "name": "username",
          "label": "用户名",
          "type": "input",
          "placeholder": "请输入用户名"
        },
        {
          "name": "status",
          "label": "状态",
          "type": "select",
          "options": [
            { "label": "启用", "value": 1 },
            { "label": "禁用", "value": 0 }
          ]
        }
      ],
      "actions": [
        {
          "label": "查询",
          "type": "primary",
          "action": "search"
        },
        {
          "label": "重置",
          "action": "reset"
        }
      ]
    },
    {
      "type": "table",
      "code": "userTable",
      "dataSource": {
        "api": "/api/user/list",
        "method": "GET"
      },
      "columns": [
        {
          "prop": "id",
          "label": "ID",
          "width": 80
        },
        {
          "prop": "username",
          "label": "用户名",
          "minWidth": 120
        },
        {
          "prop": "email",
          "label": "邮箱",
          "minWidth": 180
        },
        {
          "prop": "status",
          "label": "状态",
          "width": 100,
          "type": "tag",
          "tagConfig": {
            "field": "status",
            "mapping": {
              "1": { "text": "启用", "type": "success" },
              "0": { "text": "禁用", "type": "danger" }
            }
          }
        },
        {
          "prop": "createTime",
          "label": "创建时间",
          "width": 180
        }
      ],
      "operations": [
        {
          "label": "编辑",
          "action": "edit",
          "dialog": "editDialog"
        },
        {
          "label": "删除",
          "action": "delete",
          "confirm": {
            "title": "提示",
            "message": "确定要删除该用户吗？"
          }
        }
      ],
      "pagination": true
    }
  ],
  "dialogs": [
    {
      "code": "editDialog",
      "title": "编辑用户",
      "width": "500px",
      "fields": [
        {
          "name": "username",
          "label": "用户名",
          "type": "input",
          "required": true,
          "rules": [
            { "required": true, "message": "请输入用户名" },
            { "min": 2, "max": 50, "message": "长度在 2 到 50 个字符" }
          ]
        },
        {
          "name": "email",
          "label": "邮箱",
          "type": "input",
          "required": true,
          "rules": [
            { "required": true, "message": "请输入邮箱" },
            { "type": "email", "message": "请输入正确的邮箱格式" }
          ]
        },
        {
          "name": "status",
          "label": "状态",
          "type": "radio",
          "options": [
            { "label": "启用", "value": 1 },
            { "label": "禁用", "value": 0 }
          ]
        }
      ],
      "actions": [
        {
          "label": "取消",
          "action": "cancel"
        },
        {
          "label": "确定",
          "type": "primary",
          "action": "submit",
          "api": {
            "create": "/api/user",
            "update": "/api/user/{id}",
            "method": {
              "create": "POST",
              "update": "PUT"
            }
          }
        }
      ]
    }
  ]
}
```

### IIDP 表单字段类型

| 类型 | 说明 | 示例 |
|------|------|------|
| input | 文本输入框 | `{"type": "input", "name": "username"}` |
| select | 下拉选择框 | `{"type": "select", "options": [...]}` |
| radio | 单选框 | `{"type": "radio", "options": [...]}` |
| checkbox | 复选框 | `{"type": "checkbox", "options": [...]}` |
| date | 日期选择器 | `{"type": "date", "format": "yyyy-MM-dd"}` |
| datetime | 日期时间选择器 | `{"type": "datetime"}` |
| number | 数字输入框 | `{"type": "number", "min": 0, "max": 100}` |
| textarea | 多行文本框 | `{"type": "textarea", "rows": 4}` |

## 命名规范

### 文件命名

- 组件文件：`PascalCase.vue`（如 `UserManagement.vue`）
- 工具文件：`kebab-case.js`（如 `date-utils.js`）
- API 文件：`kebab-case.js`（如 `user-api.js`）

### 变量命名

```javascript
// 使用驼峰命名
const userName = 'admin'
const isLoading = false
const userList = []

// 常量使用大写下划线
const MAX_COUNT = 100
const API_BASE_URL = '/api'

// 私有变量使用下划线前缀
let _privateData = null
```

### 方法命名

```javascript
methods: {
  // 事件处理方法以 handle 开头
  handleClick() {},
  handleSearch() {},
  handleSubmit() {},
  
  // 获取数据方法以 fetch/get 开头
  fetchData() {},
  getUserList() {},
  
  // 设置数据方法以 set 开头
  setFormData() {},
  
  // 计算属性相关以 compute 开头
  computeTotal() {}
}
```

## 代码检查清单

生成代码后，请确认：

- [ ] 组件是否使用 `name` 属性
- [ ] data 是否是函数返回对象
- [ ] 是否正确使用 `v-model` 绑定表单
- [ ] 是否添加了必要的表单验证
- [ ] 是否处理了 loading 状态
- [ ] 是否处理了错误情况
- [ ] 是否使用 `this.$message` 提示用户
- [ ] 是否在 created/mounted 中初始化数据
- [ ] 样式是否使用 scoped
- [ ] 变量和方法命名是否符合规范