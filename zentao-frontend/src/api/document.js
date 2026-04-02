import request from '@/utils/request'

/**
 * 分页查询文档列表
 * @param {Object} params 查询参数
 * @returns {Promise}
 */
export function fetchDocumentList(params) {
  return request({
    url: '/api/documents',
    method: 'get',
    params
  })
}

/**
 * 获取文档详情
 * @param {number} id 文档ID
 * @returns {Promise}
 */
export function fetchDocumentDetail(id) {
  return request({
    url: `/api/documents/${id}`,
    method: 'get'
  })
}

/**
 * 创建文档
 * @param {Object} data 文档数据
 * @returns {Promise}
 */
export function createDocument(data) {
  return request({
    url: '/api/documents',
    method: 'post',
    data
  })
}

/**
 * 更新文档
 * @param {number} id 文档ID
 * @param {Object} data 文档数据
 * @returns {Promise}
 */
export function updateDocument(id, data) {
  return request({
    url: `/api/documents/${id}`,
    method: 'put',
    data
  })
}

/**
 * 删除文档
 * @param {number} id 文档ID
 * @returns {Promise}
 */
export function deleteDocument(id) {
  return request({
    url: `/api/documents/${id}`,
    method: 'delete'
  })
}
