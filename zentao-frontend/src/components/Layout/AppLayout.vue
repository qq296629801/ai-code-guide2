<template>
  <el-container class="app-layout">
    <Sidebar :collapsed="sidebarCollapsed" />
    <el-container>
      <Navbar @toggle-sidebar="handleToggleSidebar" />
      <el-main class="app-main">
        <router-view />
      </el-main>
    </el-container>
  </el-container>
</template>

<script>
import Sidebar from './Sidebar.vue'
import Navbar from './Navbar.vue'

export default {
  name: 'AppLayout',
  components: {
    Sidebar,
    Navbar
  },
  computed: {
    sidebarCollapsed() {
      return this.$store.state.app.sidebarCollapsed
    }
  },
  methods: {
    handleToggleSidebar() {
      this.$store.dispatch('app/toggleSidebar')
    }
  }
}
</script>

<style scoped>
.app-layout {
  width: 100%;
  height: 100vh;
}

.app-main {
  background-color: #f5f7fa;
  padding: 20px;
  overflow-y: auto;
}
</style>
