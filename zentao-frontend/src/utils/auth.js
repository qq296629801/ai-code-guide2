/**
 * Token 管理工具
 */

const TOKEN_KEY = 'zentao_token'
const USER_KEY = 'zentao_user'

/**
 * 获取 Token
 * @returns {string|null} token
 */
export function getToken() {
  return localStorage.getItem(TOKEN_KEY)
}

/**
 * 设置 Token
 * @param {string} token token值
 */
export function setToken(token) {
  localStorage.setItem(TOKEN_KEY, token)
}

/**
 * 移除 Token
 */
export function removeToken() {
  localStorage.removeItem(TOKEN_KEY)
}

/**
 * 获取用户信息
 * @returns {Object|null} 用户信息
 */
export function getUserInfo() {
  const info = localStorage.getItem(USER_KEY)
  return info ? JSON.parse(info) : null
}

/**
 * 设置用户信息
 * @param {Object} userInfo 用户信息
 */
export function setUserInfo(userInfo) {
  localStorage.setItem(USER_KEY, JSON.stringify(userInfo))
}

/**
 * 移除用户信息
 */
export function removeUserInfo() {
  localStorage.removeItem(USER_KEY)
}
