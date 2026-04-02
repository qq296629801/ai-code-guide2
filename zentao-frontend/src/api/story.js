import request from '@/utils/request'

/**
 * 分页查询需求列表
 * @param {Object} params 查询参数
 * @returns {Promise}
 */
export function fetchStoryList(params) {
  return request({
    url: '/api/stories',
    method: 'get',
    params
  })
}

/**
 * 获取需求详情
 * @param {number} id 需求ID
 * @returns {Promise}
 */
export function fetchStoryDetail(id) {
  return request({
    url: `/api/stories/${id}`,
    method: 'get'
  })
}

/**
 * 创建需求
 * @param {Object} data 需求数据
 * @returns {Promise}
 */
export function createStory(data) {
  return request({
    url: '/api/stories',
    method: 'post',
    data
  })
}

/**
 * 更新需求
 * @param {number} id 需求ID
 * @param {Object} data 需求数据
 * @returns {Promise}
 */
export function updateStory(id, data) {
  return request({
    url: `/api/stories/${id}`,
    method: 'put',
    data
  })
}

/**
 * 删除需求
 * @param {number} id 需求ID
 * @returns {Promise}
 */
export function deleteStory(id) {
  return request({
    url: `/api/stories/${id}`,
    method: 'delete'
  })
}
