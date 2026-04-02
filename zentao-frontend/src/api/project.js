import request from '@/utils/request'

/**
 * 分页查询项目列表
 * @param {Object} params 查询参数
 * @returns {Promise}
 */
export function fetchProjectList(params) {
  return request({
    url: '/api/projects',
    method: 'get',
    params
  })
}

/**
 * 获取所有项目列表
 * @returns {Promise}
 */
export function fetchAllProjects() {
  return request({
    url: '/api/projects/all',
    method: 'get'
  })
}

/**
 * 获取项目详情
 * @param {number} id 项目ID
 * @returns {Promise}
 */
export function fetchProjectDetail(id) {
  return request({
    url: `/api/projects/${id}`,
    method: 'get'
  })
}

/**
 * 创建项目
 * @param {Object} data 项目数据
 * @returns {Promise}
 */
export function createProject(data) {
  return request({
    url: '/api/projects',
    method: 'post',
    data
  })
}

/**
 * 更新项目
 * @param {number} id 项目ID
 * @param {Object} data 项目数据
 * @returns {Promise}
 */
export function updateProject(id, data) {
  return request({
    url: `/api/projects/${id}`,
    method: 'put',
    data
  })
}

/**
 * 删除项目
 * @param {number} id 项目ID
 * @returns {Promise}
 */
export function deleteProject(id) {
  return request({
    url: `/api/projects/${id}`,
    method: 'delete'
  })
}
