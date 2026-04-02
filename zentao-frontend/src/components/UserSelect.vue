<template>
  <el-select
    v-model="selectedValue"
    :placeholder="placeholder"
    :clearable="clearable"
    :filterable="filterable"
    @change="handleChange"
  >
    <el-option
      v-for="user in userList"
      :key="user.id"
      :label="user.realName || user.username"
      :value="user.id"
    />
  </el-select>
</template>

<script>
import { fetchAllUsers } from '@/api/user'

export default {
  name: 'UserSelect',
  props: {
    value: {
      type: [Number, String],
      default: null
    },
    placeholder: {
      type: String,
      default: '请选择用户'
    },
    clearable: {
      type: Boolean,
      default: true
    },
    filterable: {
      type: Boolean,
      default: true
    }
  },
  data() {
    return {
      userList: [],
      selectedValue: this.value
    }
  },
  watch: {
    value(val) {
      this.selectedValue = val
    }
  },
  created() {
    this.fetchUsers()
  },
  methods: {
    fetchUsers() {
      fetchAllUsers().then(res => {
        this.userList = res.data || []
      }).catch(() => {
        this.userList = []
      })
    },
    handleChange(val) {
      this.$emit('input', val)
      this.$emit('change', val)
    }
  }
}
</script>

<style scoped>
</style>
