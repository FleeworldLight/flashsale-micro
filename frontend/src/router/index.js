import { createRouter, createWebHistory } from 'vue-router'

const routes = [
  {
    path: '/',
    redirect: '/login'
  },
  {
    path: '/login',
    name: 'Login',
    component: () => import('@/views/Login.vue'),
    meta: { title: '登录', noCache: true }
  },
  {
    path: '/seckill',
    name: 'SeckillList',
    component: () => import('@/views/SeckillList.vue'),
    meta: { title: '秒杀列表', requiresAuth: true }
  },
  {
    path: '/seckill/:id',
    name: 'SeckillDetail',
    component: () => import('@/views/SeckillDetail.vue'),
    meta: { title: '秒杀详情', requiresAuth: true }
  },
  {
    path: '/orders',
    name: 'OrderList',
    component: () => import('@/views/OrderList.vue'),
    meta: { title: '我的订单', requiresAuth: true }
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

router.beforeEach((to, from, next) => {
  document.title = to.meta.title ? to.meta.title + ' - 电商秒杀系统' : '电商秒杀系统'
  if (to.meta.requiresAuth && !localStorage.getItem('token')) {
    next({ path: '/login', query: { redirect: to.fullPath } })
  } else {
    next()
  }
})

export default router
