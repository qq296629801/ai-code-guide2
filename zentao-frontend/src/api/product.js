import request from '@/utils/request'

/**
 * 分页查询产品列表
 * @param {Object} params 查询参数
 * @returns {Promise}
 */
export function fetchProductList(params) {
  return request({
    url: '/api/products',
    method: 'get',
    params
  })
}

/**
 * 获取所有产品列表
 * @returns {Promise}
 */
export function fetchAllProducts() {
  return request({
    url: '/api/products/all',
    method: 'get'
  })
}

/**
 * 获取产品详情
 * @param {number} id 产品ID
 * @returns {Promise}
 */
export function fetchProductDetail(id) {
  return request({
    url: `/api/products/${id}`,
    method: 'get'
  })
}

/**
 * 创建产品
 * @param {Object} data 产品数据
 * @returns {Promise}
 */
export function createProduct(data) {
  return request({
    url: '/api/products',
    method: 'post',
    data
  })
}

/**
 * 更新产品
 * @param {number} id 产品ID
 * @param {Object} data 产品数据
 * @returns {Promise}
 */
export function updateProduct(id, data) {
  return request({
    url: `/api/products/${id}`,
    method: 'put',
    data
  })
}

/**
 * 删除产品
 * @param {number} id 产品ID
 * @returns {Promise}
 */
export function deleteProduct(id) {
  return request({
    url: `/api/products/${id}`,
    method: 'delete'
  })
}
