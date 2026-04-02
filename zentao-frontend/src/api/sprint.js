import request from '@/utils/request'

/**
 * 获取迭代列表
 * @param {number} projectId 项目ID
 * @returns {Promise}
 */
export function fetchSprintList(projectId) {
  return request({
    url: '/api/sprints',
    method: 'get',
    params: { projectId }
  })
}

/**
 * 获取迭代详情
 * @param {number} id 迭代ID
 * @returns {Promise}
 */
export function fetchSprintDetail(id) {
  return request({
    url: `/api/sprints/${id}`,
    method: 'get'
  })
}

/**
 * 创建迭代
 * @param {Object} data 迭代数据
 * @returns {Promise}
 */
export function createSprint(data) {
  return request({
    url: '/api/sprints',
    method: 'post',
    data
  })
}

/**
 * 更新迭代
 * @param {number} id 迭代ID
 * @param {Object} data 迭代数据
 * @returns {Promise}
 */
export function updateSprint(id, data) {
  return request({
    url: `/api/sprints/${id}`,
    method: 'put',
    data
  })
}

/**
 * 删除迭代
 * @param {number} id 迭代ID
 * @returns {Promise}
 */
export function deleteSprint(id) {
  return request({
    url: `/api/sprints/${id}`,
    method: 'delete'
  })
}
