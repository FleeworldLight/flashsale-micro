import request from '@/utils/request'

export function loginApi(data) {
  return request({
    url: '/auth/user/login',
    method: 'post',
    data
  })
}

export function registerApi(data) {
  return request({
    url: '/auth/user/register',
    method: 'post',
    data
  })
}

export function getSeckillListApi() {
  return request({
    url: '/seckill/seckill/list',
    method: 'get'
  })
}

export function getSeckillDetailApi(id) {
  return request({
    url: '/seckill/seckill/detail/' + id,
    method: 'get'
  })
}

export function doSeckillApi(seckillId) {
  return request({
    url: '/seckill/seckill/doSeckill/' + seckillId,
    method: 'post'
  })
}

export function getOrderListApi() {
  return request({
    url: '/order/order/list',
    method: 'get'
  })
}
