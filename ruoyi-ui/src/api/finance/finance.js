import request from '@/utils/request'

// 查询账套管理列表
export function listFinance(query) {
  return request({
    url: '/finance/finance/list',
    method: 'get',
    params: query
  })
}

// 查询账套管理详细
export function getFinance(id) {
  return request({
    url: '/finance/finance/' + id,
    method: 'get'
  })
}

// 新增账套管理
export function addFinance(data) {
  return request({
    url: '/finance/finance',
    method: 'post',
    data: data
  })
}

// 修改账套管理
export function updateFinance(data) {
  return request({
    url: '/finance/finance',
    method: 'put',
    data: data
  })
}

// 删除账套管理
export function delFinance(id) {
  return request({
    url: '/finance/finance/' + id,
    method: 'delete'
  })
}
