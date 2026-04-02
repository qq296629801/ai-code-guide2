<template>
  <el-header class="navbar" height="60px">
    <div class="navbar-left">
      <i
        class="el-icon-s-fold toggle-btn"
        @click="handleToggle"
      ></i>
      <el-breadcrumb separator="/">
        <el-breadcrumb-item
          v-for="item in breadcrumbs"
          :key="item.path"
        >
          {{ item.meta && item.meta.title ? item.meta.title : '' }}
        </el-breadcrumb-item>
      </el-breadcrumb>
    </div>
    <div class="navbar-right">
      <el-dropdown @command="handleCommand">
        <span class="el-dropdown-link">
          <i class="el-icon-user-solid"></i>
          {{ username || '用户' }}
          <i class="el-icon-arrow-down el-icon--right"></i>
        </span>
        <el-dropdown-menu slot="dropdown">
          <el-dropdown-item command="logout">退出登录</el-dropdown-item>
        </el-dropdown-menu>
      </el-dropdown>
    </div>
  </el-header>
</template>

<script>
export default {
  name: 'NavbarTop',
  computed: {
    username() {
      return this.$store.state.user.realName || this.$store.state.user.username
    },
    breadcrumbs() {
      return this.$route.matched.filter(item => item.meta && item.meta.title)
    }
  },
  methods: {
    handleToggle() {
      this.$emit('toggle-sidebar')
    },
    handleCommand(command) {
      if (command === 'logout') {
        this.handleLogout()
      }
    },
    handleLogout() {
      this.$store.dispatch('user/logout').then(() => {
        this.$router.push('/login')
      })
    }
  }
}
</script>

<style scoped>
.navbar {
  display: flex;
  align-items: center;
  justify-content: space-between;
  background-color: #fff;
  border-bottom: 1px solid #e6e6e6;
  padding: 0 20px;
}

.navbar-left {
  display: flex;
  align-items: center;
}

.toggle-btn {
  font-size: 20px;
  cursor: pointer;
  margin-right: 16px;
  color: #606266;
}

.toggle-btn:hover {
  color: #409EFF;
}

.navbar-right {
  display: flex;
  align-items: center;
}

.el-dropdown-link {
  cursor: pointer;
  color: #606266;
  display: flex;
  align-items: center;
}

.el-dropdown-link:hover {
  color: #409EFF;
}
</style>
