import request from '@/utils/request'

// 查询账目记录列表
export function listAccount(query) {
  return request({
    url: '/account/account/list',
    method: 'get',
    params: query
  })
}

// 查询账目记录详细
export function getAccount(id) {
  return request({
    url: '/account/account/' + id,
    method: 'get'
  })
}

// 新增账目记录
export function addAccount(data) {
  return request({
    url: '/account/account',
    method: 'post',
    data: data
  })
}

// 修改账目记录
export function updateAccount(data) {
  return request({
    url: '/account/account',
    method: 'put',
    data: data
  })
}

// 删除账目记录
export function delAccount(id) {
  return request({
    url: '/account/account/' + id,
    method: 'delete'
  })
}
