import request from '@/utils/request'

/**
 * 分页查询测试用例列表
 * @param {Object} params 查询参数
 * @returns {Promise}
 */
export function fetchTestCaseList(params) {
  return request({
    url: '/api/test-cases',
    method: 'get',
    params
  })
}

/**
 * 获取测试用例详情
 * @param {number} id 测试用例ID
 * @returns {Promise}
 */
export function fetchTestCaseDetail(id) {
  return request({
    url: `/api/test-cases/${id}`,
    method: 'get'
  })
}

/**
 * 创建测试用例
 * @param {Object} data 测试用例数据
 * @returns {Promise}
 */
export function createTestCase(data) {
  return request({
    url: '/api/test-cases',
    method: 'post',
    data
  })
}

/**
 * 更新测试用例
 * @param {number} id 测试用例ID
 * @param {Object} data 测试用例数据
 * @returns {Promise}
 */
export function updateTestCase(id, data) {
  return request({
    url: `/api/test-cases/${id}`,
    method: 'put',
    data
  })
}

/**
 * 删除测试用例
 * @param {number} id 测试用例ID
 * @returns {Promise}
 */
export function deleteTestCase(id) {
  return request({
    url: `/api/test-cases/${id}`,
    method: 'delete'
  })
}
