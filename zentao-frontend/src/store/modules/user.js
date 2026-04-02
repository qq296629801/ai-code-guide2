import { getToken, setToken, removeToken, getUserInfo, setUserInfo, removeUserInfo } from '@/utils/auth'
import { login, logout } from '@/api/auth'

const state = {
  token: getToken(),
  userId: null,
  username: '',
  realName: ''
}

const mutations = {
  SET_TOKEN(state, token) {
    state.token = token
  },
  SET_USER_INFO(state, userInfo) {
    state.userId = userInfo.userId
    state.username = userInfo.username
    state.realName = userInfo.realName
  },
  CLEAR_USER(state) {
    state.token = null
    state.userId = null
    state.username = ''
    state.realName = ''
  }
}

const actions = {
  /**
   * 用户登录
   * @param {Object} loginForm 登录表单
   * @returns {Promise}
   */
  login({ commit }, loginForm) {
    return new Promise((resolve, reject) => {
      login(loginForm).then(res => {
        const { token, userId, username, realName } = res.data
        commit('SET_TOKEN', token)
        commit('SET_USER_INFO', { userId, username, realName })
        setToken(token)
        setUserInfo({ userId, username, realName })
        resolve(res)
      }).catch(error => {
        reject(error)
      })
    })
  },

  /**
   * 用户登出
   * @returns {Promise}
   */
  logout({ commit }) {
    return new Promise((resolve, reject) => {
      logout().then(() => {
        commit('CLEAR_USER')
        removeToken()
        removeUserInfo()
        resolve()
      }).catch(error => {
        commit('CLEAR_USER')
        removeToken()
        removeUserInfo()
        reject(error)
      })
    })
  },

  /**
   * 恢复用户信息
   */
  restoreUser({ commit }) {
    const userInfo = getUserInfo()
    if (userInfo) {
      commit('SET_USER_INFO', userInfo)
    }
  }
}

export default {
  namespaced: true,
  state,
  mutations,
  actions
}
