import axios from 'axios'
import { Message } from 'element-ui'
import { getToken, removeToken } from '@/utils/auth'
import router from '@/router'

/**
 * 创建 Axios 实例
 */
const service = axios.create({
  baseURL: process.env.VUE_APP_API_BASE_URL || '',
  timeout: 15000
})

/**
 * 请求拦截器
 */
service.interceptors.request.use(
  config => {
    const token = getToken()
    if (token) {
      config.headers['Authorization'] = 'Bearer ' + token
    }
    return config
  },
  error => {
    console.error('请求错误：', error)
    return Promise.reject(error)
  }
)

/**
 * 响应拦截器
 */
service.interceptors.response.use(
  response => {
    const res = response.data
    if (res.code !== 200) {
      Message({
        message: res.message || '请求失败',
        type: 'error',
        duration: 3000
      })
      return Promise.reject(new Error(res.message || '请求失败'))
    }
    return res
  },
  error => {
    if (error.response) {
      const status = error.response.status
      if (status === 401) {
        Message({
          message: '登录已过期，请重新登录',
          type: 'warning',
          duration: 3000
        })
        removeToken()
        router.push('/login')
      } else if (status === 403) {
        Message({
          message: '没有权限访问',
          type: 'warning',
          duration: 3000
        })
      } else {
        Message({
          message: error.response.data?.message || '服务器错误',
          type: 'error',
          duration: 3000
        })
      }
    } else {
      Message({
        message: '网络连接失败',
        type: 'error',
        duration: 3000
      })
    }
    return Promise.reject(error)
  }
)

export default service
