import request from '@/utils/request'

// 查询发票管理列表
export function listFapiao(query) {
  return request({
    url: '/fapiao/fapiao/list',
    method: 'get',
    params: query
  })
}

// 查询发票管理详细
export function getFapiao(id) {
  return request({
    url: '/fapiao/fapiao/' + id,
    method: 'get'
  })
}

// 新增发票管理
export function addFapiao(data) {
  return request({
    url: '/fapiao/fapiao',
    method: 'post',
    data: data
  })
}

// 修改发票管理
export function updateFapiao(data) {
  return request({
    url: '/fapiao/fapiao',
    method: 'put',
    data: data
  })
}

// 删除发票管理
export function delFapiao(id) {
  return request({
    url: '/fapiao/fapiao/' + id,
    method: 'delete'
  })
}
