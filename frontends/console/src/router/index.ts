import { createRouter, createWebHistory } from 'vue-router';
import AdminLayout from '@/layouts/AdminLayout.vue';

const routes = [
  { path: '/login', component: () => import('@/views/Login.vue'), meta: { public: true } },
  { path: '/', component: AdminLayout, redirect: '/dashboard', children: [
    { path: 'dashboard', component: () => import('@/views/Dashboard.vue'), meta: { title: '总览' } },
    { path: 'merchant/list', component: () => import('@/views/MerchantList.vue'), meta: { title: '商家管理' } },
    { path: 'fruit/list', component: () => import('@/views/FruitList.vue'), meta: { title: '水果管理' } },
    { path: 'fruit/category', component: () => import('@/views/Category.vue'), meta: { title: '分类管理' } },
    { path: 'order/list', component: () => import('@/views/OrderList.vue'), meta: { title: '订单管理' } },
    { path: 'inventory', component: () => import('@/views/Inventory.vue'), meta: { title: '库存管理' } },
    { path: 'user/list', component: () => import('@/views/UserList.vue'), meta: { title: '用户管理' } },
    { path: 'member/list', component: () => import('@/views/MemberList.vue'), meta: { title: '会员管理' } },
    { path: 'promotion/coupon', component: () => import('@/views/CouponList.vue'), meta: { title: '优惠券' } },
    { path: 'promotion/seckill', component: () => import('@/views/SeckillList.vue'), meta: { title: '秒杀活动' } },
    { path: 'report/daily', component: () => import('@/views/ReportDaily.vue'), meta: { title: '数据报表' } },
    { path: 'audit/list', component: () => import('@/views/AuditList.vue'), meta: { title: '风控审计' } },
    { path: 'settings', component: () => import('@/views/Settings.vue'), meta: { title: '系统设置' } },
  ]},
];

const router = createRouter({ history: createWebHistory(), routes });
router.beforeEach((to, _from, next) => {
  if (!to.meta.public && !localStorage.getItem('fruit_admin_token')) {
    next({ path: '/login', query: { redirect: to.fullPath } });
  } else next();
});
export default router;
