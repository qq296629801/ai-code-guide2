import request from '@/utils/request'

/**
 * 分页查询任务列表
 * @param {Object} params 查询参数
 * @returns {Promise}
 */
export function fetchTaskList(params) {
  return request({
    url: '/api/tasks',
    method: 'get',
    params
  })
}

/**
 * 获取看板任务列表
 * @param {number} sprintId 迭代ID
 * @returns {Promise}
 */
export function fetchBoardTasks(sprintId) {
  return request({
    url: '/api/tasks/board',
    method: 'get',
    params: { sprintId }
  })
}

/**
 * 获取任务详情
 * @param {number} id 任务ID
 * @returns {Promise}
 */
export function fetchTaskDetail(id) {
  return request({
    url: `/api/tasks/${id}`,
    method: 'get'
  })
}

/**
 * 创建任务
 * @param {Object} data 任务数据
 * @returns {Promise}
 */
export function createTask(data) {
  return request({
    url: '/api/tasks',
    method: 'post',
    data
  })
}

/**
 * 更新任务
 * @param {number} id 任务ID
 * @param {Object} data 任务数据
 * @returns {Promise}
 */
export function updateTask(id, data) {
  return request({
    url: `/api/tasks/${id}`,
    method: 'put',
    data
  })
}

/**
 * 删除任务
 * @param {number} id 任务ID
 * @returns {Promise}
 */
export function deleteTask(id) {
  return request({
    url: `/api/tasks/${id}`,
    method: 'delete'
  })
}
