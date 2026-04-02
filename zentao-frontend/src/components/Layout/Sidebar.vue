<template>
  <el-aside :width="collapsed ? '64px' : '220px'" class="sidebar">
    <div class="logo">
      <span v-if="!collapsed">禅道</span>
      <span v-else>ZT</span>
    </div>
    <el-menu
      :default-active="activeMenu"
      :collapse="collapsed"
      background-color="#304156"
      text-color="#bfcbd9"
      active-text-color="#409EFF"
      router
    >
      <el-menu-item index="/dashboard">
        <i class="el-icon-s-home"></i>
        <span slot="title">仪表盘</span>
      </el-menu-item>

      <el-submenu index="product">
        <template slot="title">
          <i class="el-icon-s-goods"></i>
          <span>产品管理</span>
        </template>
        <el-menu-item index="/product/list">产品列表</el-menu-item>
      </el-submenu>

      <el-submenu index="project">
        <template slot="title">
          <i class="el-icon-s-cooperation"></i>
          <span>项目管理</span>
        </template>
        <el-menu-item index="/project/list">项目列表</el-menu-item>
      </el-submenu>

      <el-submenu index="quality">
        <template slot="title">
          <i class="el-icon-s-flag"></i>
          <span>质量管理</span>
        </template>
        <el-menu-item index="/quality/bugs">Bug管理</el-menu-item>
        <el-menu-item index="/quality/test-cases">测试用例</el-menu-item>
      </el-submenu>

      <el-menu-item index="/document">
        <i class="el-icon-document"></i>
        <span slot="title">文档管理</span>
      </el-menu-item>

      <el-submenu index="system">
        <template slot="title">
          <i class="el-icon-setting"></i>
          <span>系统管理</span>
        </template>
        <el-menu-item index="/system/users">用户管理</el-menu-item>
        <el-menu-item index="/system/roles">角色管理</el-menu-item>
      </el-submenu>
    </el-menu>
  </el-aside>
</template>

<script>
export default {
  name: 'SidebarMenu',
  props: {
    collapsed: {
      type: Boolean,
      default: false
    }
  },
  computed: {
    activeMenu() {
      return this.$route.path
    }
  }
}
</script>

<style scoped>
.sidebar {
  background-color: #304156;
  height: 100vh;
  overflow-y: auto;
  transition: width 0.3s;
}

.logo {
  height: 60px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: #fff;
  font-size: 20px;
  font-weight: bold;
  border-bottom: 1px solid #3a4a5e;
}

.el-menu {
  border-right: none;
}
</style>
