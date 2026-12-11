<script setup lang="ts">
import { ref, computed, onMounted } from 'vue';
import { Layout, Menu, Avatar, Dropdown } from 'ant-design-vue';
import { useRouter, useRoute } from 'vue-router';
import { useAuthStore } from '@/stores/auth';

const { Sider, Header, Content } = Layout;
const collapsed = ref(false);
const router = useRouter();
const route = useRoute();
const authStore = useAuthStore();

const defaultMenu: any[] = [
  { key: '/dashboard', label: '总览' },
  { key: '/merchant/list', label: '商家管理' },
  { key: '/fruit/list', label: '水果管理' },
  { key: '/fruit/category', label: '分类管理' },
  { key: '/order/list', label: '订单管理' },
  { key: '/inventory', label: '库存管理' },
  { key: '/user/list', label: '用户管理' },
  { key: '/member/list', label: '会员管理' },
  { key: '/promotion', label: '营销活动', children: [
    { key: '/promotion/coupon', label: '优惠券' },
    { key: '/promotion/seckill', label: '秒杀活动' },
  ]},
  { key: '/report/daily', label: '数据报表' },
  { key: '/audit/list', label: '风控审计' },
  { key: '/settings', label: '系统设置' },
];

const items = computed(() => authStore.menus?.length ? authStore.menus : defaultMenu);

const userMenu = [
  { key: 'profile', label: '个人信息' },
  { key: 'logout', label: '退出登录' },
];

function onUserClick({ key }: any) {
  if (key === 'logout') authStore.logout();
}

onMounted(async () => {
  if (!authStore.menus?.length) {
    try { await authStore.fetchMenus(); } catch {}
  }
});
</script>
<template>
  <Layout style="height:100vh">
    <Sider v-model:collapsed="collapsed" collapsible theme="dark" width="200">
      <div class="logo">🍎 飘香水果</div>
      <Menu theme="dark" mode="inline" :selected-keys="[route.path]" :items="items" @click="({ key }: any) => router.push(key)" />
    </Sider>
    <Layout>
      <Header class="header">
        <span class="title">管理后台</span>
        <Dropdown :menu="{ items: userMenu, onClick: onUserClick }">
          <div class="user-info">
            <Avatar :size="32">{{ authStore.username?.[0] || 'A' }}</Avatar>
            <span style="margin-left:8px;">{{ authStore.nickname || authStore.username || 'admin' }}</span>
          </div>
        </Dropdown>
      </Header>
      <Content class="content">
        <router-view v-slot="{ Component }">
          <transition name="fade" mode="out-in">
            <component :is="Component" />
          </transition>
        </router-view>
      </Content>
    </Layout>
  </Layout>
</template>

<style scoped>
.logo { height: 64px; display: flex; align-items: center; justify-content: center; color: #fff; font-weight: bold; font-size: 16px; }
.header { background: #fff; padding: 0 24px; display: flex; justify-content: space-between; align-items: center; box-shadow: 0 1px 4px rgba(0,21,41,.08); }
.header .title { font-size: 18px; font-weight: 600; }
.user-info { cursor: pointer; display: flex; align-items: center; }
.content { margin: 16px; padding: 24px; background: #f0f2f5; min-height: 280px; }
.fade-enter-active, .fade-leave-active { transition: opacity .2s; }
.fade-enter-from, .fade-leave-to { opacity: 0; }
</style>
