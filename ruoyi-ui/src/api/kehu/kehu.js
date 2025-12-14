import request from '@/utils/request'

// 查询客户信息列表
export function listKehu(query) {
  return request({
    url: '/kehu/kehu/list',
    method: 'get',
    params: query
  })
}

// 查询客户信息详细
export function getKehu(id) {
  return request({
    url: '/kehu/kehu/' + id,
    method: 'get'
  })
}

// 新增客户信息
export function addKehu(data) {
  return request({
    url: '/kehu/kehu',
    method: 'post',
    data: data
  })
}

// 修改客户信息
export function updateKehu(data) {
  return request({
    url: '/kehu/kehu',
    method: 'put',
    data: data
  })
}

// 删除客户信息
export function delKehu(id) {
  return request({
    url: '/kehu/kehu/' + id,
    method: 'delete'
  })
}
