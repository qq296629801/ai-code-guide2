<template>
  <el-tag :type="tagType" size="small">{{ value }}</el-tag>
</template>

<script>
const PRIORITY_TYPE_MAP = {
  P0: 'danger',
  P1: 'warning',
  P2: '',
  P3: 'info'
}

export default {
  name: 'PriorityTag',
  props: {
    value: {
      type: String,
      default: 'P2'
    }
  },
  computed: {
    tagType() {
      return PRIORITY_TYPE_MAP[this.value] || 'info'
    }
  }
}
</script>

<style scoped>
</style>
