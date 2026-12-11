import { createRouter, createWebHistory } from 'vue-router';
import MainLayout from '@/layouts/MainLayout.vue';
import UserLayout from '@/layouts/UserLayout.vue';

const routes = [
  { path: '/', component: MainLayout, children: [
    { path: '', component: () => import('@/views/Home.vue'), name: 'home', meta: { title: '首页' } },
    { path: 'fruits', component: () => import('@/views/FruitList.vue'), name: 'fruit-list', meta: { title: '水果大全' } },
    { path: 'fruit/:id', component: () => import('@/views/FruitDetail.vue'), name: 'fruit-detail', meta: { title: '水果详情' } },
    { path: 'category/:id', component: () => import('@/views/Category.vue'), name: 'category', meta: { title: '分类水果' } },
    { path: 'flash-sale', component: () => import('@/views/FlashSale.vue'), name: 'flash-sale', meta: { title: '限时秒杀' } },
    { path: 'promotion', component: () => import('@/views/Promotion.vue'), name: 'promotion', meta: { title: '会员活动' } },
    { path: 'search', component: () => import('@/views/Search.vue'), name: 'search', meta: { title: '搜索' } },
    { path: 'login', component: () => import('@/views/Login.vue'), name: 'login', meta: { title: '登录', public: true } },
    { path: 'register', component: () => import('@/views/Register.vue'), name: 'register', meta: { title: '注册', public: true } },
  ]},
  { path: '/cart', component: () => import('@/views/Cart.vue'), meta: { title: '购物车' } },
  { path: '/checkout', component: () => import('@/views/Checkout.vue'), meta: { title: '结算', auth: true } },
  { path: '/order/list', component: () => import('@/views/OrderList.vue'), meta: { title: '我的订单', auth: true } },
  { path: '/order/create', component: () => import('@/views/OrderCreate.vue'), meta: { title: '创建订单', auth: true } },
  { path: '/user', component: UserLayout, meta: { auth: true }, children: [
    { path: '', component: () => import('@/views/UserCenter.vue'), meta: { title: '会员中心' } },
    { path: 'orders', component: () => import('@/views/OrderList.vue'), meta: { title: '我的订单' } },
    { path: 'points', component: () => import('@/views/UserCenter.vue'), meta: { title: '积分兑换' } },
  ]},
  { path: '/:pathMatch(.*)*', component: () => import('@/views/NotFound.vue'), meta: { title: '404' } },
];

const router = createRouter({ history: createWebHistory(), routes });
router.beforeEach((to, _from, next) => {
  if (to.meta.auth && !localStorage.getItem('fruit_access_token'))
    next({ name: 'login', query: { redirect: to.fullPath } });
  else next();
});
export default router;
