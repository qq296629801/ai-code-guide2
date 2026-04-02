<template>
  <div class="role-management">
    <div class="table-area">
      <div style="margin-bottom: 16px;">
        <el-button type="primary" icon="el-icon-plus" @click="handleAdd">新增角色</el-button>
      </div>

      <el-table :data="roleList" border style="width: 100%">
        <el-table-column prop="name" label="角色名称" />
        <el-table-column prop="code" label="角色编码" width="150" />
        <el-table-column prop="description" label="描述" show-overflow-tooltip />
        <el-table-column prop="status" label="状态" width="100" align="center">
          <template slot-scope="scope">
            <el-tag :type="scope.row.status === 1 ? 'success' : 'danger'" size="small">
              {{ scope.row.status === 1 ? '启用' : '禁用' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="180" fixed="right">
          <template slot-scope="scope">
            <el-button size="mini" type="primary" @click="handleEdit(scope.row)">编辑</el-button>
            <el-button size="mini" type="danger" @click="handleDelete(scope.row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </div>

    <el-dialog :title="dialogTitle" :visible.sync="dialogVisible" width="500px">
      <el-form ref="formRef" :model="form" :rules="formRules" label-width="100px">
        <el-form-item label="角色名称" prop="name">
          <el-input v-model="form.name" placeholder="请输入角色名称" />
        </el-form-item>
        <el-form-item label="角色编码" prop="code">
          <el-input v-model="form.code" placeholder="请输入角色编码" :disabled="isEdit" />
        </el-form-item>
        <el-form-item label="描述" prop="description">
          <el-input v-model="form.description" type="textarea" :rows="3" placeholder="请输入描述" />
        </el-form-item>
        <el-form-item label="状态" prop="status">
          <el-radio-group v-model="form.status">
            <el-radio :label="1">启用</el-radio>
            <el-radio :label="0">禁用</el-radio>
          </el-radio-group>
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
export default {
  name: 'RoleManagement',
  data() {
    return {
      roleList: [
        { id: 1, name: '管理员', code: 'admin', description: '系统管理员，拥有所有权限', status: 1 },
        { id: 2, name: '开发人员', code: 'developer', description: '负责项目开发工作', status: 1 },
        { id: 3, name: '测试人员', code: 'tester', description: '负责项目测试工作', status: 1 },
        { id: 4, name: '产品经理', code: 'pm', description: '负责产品规划和需求管理', status: 1 }
      ],
      dialogVisible: false,
      dialogTitle: '新增角色',
      isEdit: false,
      editIndex: -1,
      form: {
        name: '',
        code: '',
        description: '',
        status: 1
      },
      formRules: {
        name: [{ required: true, message: '请输入角色名称', trigger: 'blur' }],
        code: [{ required: true, message: '请输入角色编码', trigger: 'blur' }]
      }
    }
  },
  methods: {
    handleAdd() {
      this.dialogTitle = '新增角色'
      this.isEdit = false
      this.editIndex = -1
      this.form = { name: '', code: '', description: '', status: 1 }
      this.dialogVisible = true
      this.$nextTick(() => {
        this.$refs.formRef && this.$refs.formRef.clearValidate()
      })
    },
    handleEdit(row) {
      this.dialogTitle = '编辑角色'
      this.isEdit = true
      this.editIndex = this.roleList.findIndex(r => r.id === row.id)
      this.form = { ...row }
      this.dialogVisible = true
    },
    handleSubmit() {
      this.$refs.formRef.validate(valid => {
        if (!valid) {
          return
        }
        if (this.isEdit) {
          this.$set(this.roleList, this.editIndex, { ...this.form })
          this.$message.success('更新成功')
        } else {
          const maxId = Math.max(...this.roleList.map(r => r.id), 0)
          this.roleList.push({ ...this.form, id: maxId + 1 })
          this.$message.success('创建成功')
        }
        this.dialogVisible = false
      })
    },
    handleDelete(row) {
      this.$confirm('确定要删除该角色吗？', '提示', { type: 'warning' }).then(() => {
        const index = this.roleList.findIndex(r => r.id === row.id)
        if (index > -1) {
          this.roleList.splice(index, 1)
          this.$message.success('删除成功')
        }
      }).catch(() => {})
    }
  }
}
</script>

<style scoped>
</style>
