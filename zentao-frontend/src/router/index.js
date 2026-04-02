import Vue from 'vue'
import VueRouter from 'vue-router'
import { getToken } from '@/utils/auth'

Vue.use(VueRouter)

const routes = [
  {
    path: '/login',
    name: 'Login',
    component: () => import('@/views/login/LoginPage.vue'),
    meta: { title: '登录' }
  },
  {
    path: '/',
    component: () => import('@/components/Layout/AppLayout.vue'),
    redirect: '/dashboard',
    children: [
      {
        path: 'dashboard',
        name: 'Dashboard',
        component: () => import('@/views/dashboard/DashboardPage.vue'),
        meta: { title: '仪表盘' }
      },
      {
        path: 'product/list',
        name: 'ProductList',
        component: () => import('@/views/product/ProductList.vue'),
        meta: { title: '产品列表' }
      },
      {
        path: 'product/:id',
        name: 'ProductDetail',
        component: () => import('@/views/product/ProductDetail.vue'),
        meta: { title: '产品详情' }
      },
      {
        path: 'product/:id/stories',
        name: 'StoryManagement',
        component: () => import('@/views/product/StoryManagement.vue'),
        meta: { title: '需求管理' }
      },
      {
        path: 'project/list',
        name: 'ProjectList',
        component: () => import('@/views/project/ProjectList.vue'),
        meta: { title: '项目列表' }
      },
      {
        path: 'project/:id',
        name: 'ProjectDetail',
        component: () => import('@/views/project/ProjectDetail.vue'),
        meta: { title: '项目详情' }
      },
      {
        path: 'project/:id/sprints',
        name: 'SprintBoard',
        component: () => import('@/views/project/SprintBoard.vue'),
        meta: { title: '迭代看板' }
      },
      {
        path: 'project/:id/tasks',
        name: 'TaskManagement',
        component: () => import('@/views/project/TaskManagement.vue'),
        meta: { title: '任务管理' }
      },
      {
        path: 'quality/bugs',
        name: 'BugManagement',
        component: () => import('@/views/quality/BugManagement.vue'),
        meta: { title: 'Bug管理' }
      },
      {
        path: 'quality/test-cases',
        name: 'TestCaseList',
        component: () => import('@/views/quality/TestCaseList.vue'),
        meta: { title: '测试用例' }
      },
      {
        path: 'document',
        name: 'DocumentManagement',
        component: () => import('@/views/document/DocumentManagement.vue'),
        meta: { title: '文档管理' }
      },
      {
        path: 'system/users',
        name: 'UserManagement',
        component: () => import('@/views/system/UserManagement.vue'),
        meta: { title: '用户管理' }
      },
      {
        path: 'system/roles',
        name: 'RoleManagement',
        component: () => import('@/views/system/RoleManagement.vue'),
        meta: { title: '角色管理' }
      }
    ]
  }
]

const router = new VueRouter({
  mode: 'history',
  routes
})

/**
 * 路由守卫
 */
router.beforeEach((to, from, next) => {
  const token = getToken()
  if (to.path === '/login') {
    next()
  } else {
    if (token) {
      next()
    } else {
      next('/login')
    }
  }
})

export default router
