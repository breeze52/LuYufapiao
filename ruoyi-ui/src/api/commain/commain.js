import request from '@/utils/request'

// 查询机构管理列表
export function listCommain(query) {
  return request({
    url: '/commain/commain/list',
    method: 'get',
    params: query
  })
}

// 查询机构管理详细
export function getCommain(id) {
  return request({
    url: '/commain/commain/' + id,
    method: 'get'
  })
}

// 新增机构管理
export function addCommain(data) {
  return request({
    url: '/commain/commain',
    method: 'post',
    data: data
  })
}

// 修改机构管理
export function updateCommain(data) {
  return request({
    url: '/commain/commain',
    method: 'put',
    data: data
  })
}

// 删除机构管理
export function delCommain(id) {
  return request({
    url: '/commain/commain/' + id,
    method: 'delete'
  })
}
