<template>
  <el-tag :type="tagType" size="small">{{ label }}</el-tag>
</template>

<script>
const STATUS_MAP = {
  active: { label: '激活', type: 'success' },
  closed: { label: '已关闭', type: 'info' },
  draft: { label: '草稿', type: 'info' },
  resolved: { label: '已解决', type: 'success' },
  confirmed: { label: '已确认', type: 'warning' },
  notStarted: { label: '未开始', type: 'info' },
  inProgress: { label: '进行中', type: '' },
  completed: { label: '已完成', type: 'success' },
  suspended: { label: '已挂起', type: 'warning' },
  cancelled: { label: '已取消', type: 'danger' },
  planning: { label: '规划中', type: 'info' },
  normal: { label: '正常', type: '' },
  blocked: { label: '阻塞', type: 'danger' }
}

export default {
  name: 'StatusTag',
  props: {
    value: {
      type: String,
      default: ''
    }
  },
  computed: {
    tagType() {
      const item = STATUS_MAP[this.value]
      return item ? item.type : 'info'
    },
    label() {
      const item = STATUS_MAP[this.value]
      return item ? item.label : this.value
    }
  }
}
</script>

<style scoped>
</style>
