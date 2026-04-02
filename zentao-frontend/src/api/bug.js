import request from '@/utils/request'

/**
 * 分页查询Bug列表
 * @param {Object} params 查询参数
 * @returns {Promise}
 */
export function fetchBugList(params) {
  return request({
    url: '/api/bugs',
    method: 'get',
    params
  })
}

/**
 * 获取Bug详情
 * @param {number} id Bug ID
 * @returns {Promise}
 */
export function fetchBugDetail(id) {
  return request({
    url: `/api/bugs/${id}`,
    method: 'get'
  })
}

/**
 * 创建Bug
 * @param {Object} data Bug数据
 * @returns {Promise}
 */
export function createBug(data) {
  return request({
    url: '/api/bugs',
    method: 'post',
    data
  })
}

/**
 * 更新Bug
 * @param {number} id Bug ID
 * @param {Object} data Bug数据
 * @returns {Promise}
 */
export function updateBug(id, data) {
  return request({
    url: `/api/bugs/${id}`,
    method: 'put',
    data
  })
}

/**
 * 解决Bug
 * @param {number} id Bug ID
 * @param {string} resolution 解决方案
 * @returns {Promise}
 */
export function resolveBug(id, resolution) {
  return request({
    url: `/api/bugs/${id}/resolve`,
    method: 'put',
    data: { resolution }
  })
}

/**
 * 关闭Bug
 * @param {number} id Bug ID
 * @returns {Promise}
 */
export function closeBug(id) {
  return request({
    url: `/api/bugs/${id}/close`,
    method: 'put'
  })
}

/**
 * 删除Bug
 * @param {number} id Bug ID
 * @returns {Promise}
 */
export function deleteBug(id) {
  return request({
    url: `/api/bugs/${id}`,
    method: 'delete'
  })
}
