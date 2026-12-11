<template>
  <el-container class="user-layout">
    <el-header class="header">
      <div class="logo" @click="$router.push('/')">🍎 飘香水果</div>
      <div class="breadcrumb">
        <el-breadcrumb separator="/">
          <el-breadcrumb-item :to="{ path: '/' }">首页</el-breadcrumb-item>
          <el-breadcrumb-item>{{ title }}</el-breadcrumb-item>
        </el-breadcrumb>
      </div>
    </el-header>
    <el-container>
      <el-aside width="200px" class="aside">
        <div class="user-card">
          <el-avatar :size="56" :src="userStore.avatar">{{ (userStore.nickname || 'U').slice(0,1) }}</el-avatar>
          <div class="nickname">{{ userStore.nickname || '未登录' }}</div>
          <el-tag :type="levelTagType">{{ userStore.levelName || '普通会员' }}</el-tag>
          <div class="points">积分：{{ userStore.points || 0 }}</div>
        </div>
        <el-menu :default-active="$route.path" router>
          <el-menu-item index="/user">会员中心</el-menu-item>
          <el-menu-item index="/user/orders">我的订单</el-menu-item>
          <el-menu-item index="/user/points">积分兑换</el-menu-item>
          <el-menu-item index="/user/address">收货地址</el-menu-item>
          <el-menu-item index="/user/settings">账号设置</el-menu-item>
        </el-menu>
      </el-aside>
      <el-main>
        <router-view />
      </el-main>
    </el-container>
  </el-container>
</template>

<script setup lang="ts">
import { computed } from 'vue';
import { useRoute } from 'vue-router';
import { useUserStore } from '@/stores/user';

const route = useRoute();
const userStore = useUserStore();
const title = computed(() => (route.meta.title as string) || '会员中心');
const levelTagType = computed(() => {
  switch (userStore.level) {
    case 3: return 'danger';
    case 2: return 'warning';
    case 1: return 'success';
    default: return 'info';
  }
});
</script>

<style scoped>
.user-layout { min-height: 100vh; background: #f5f7fa; }
.header { display: flex; align-items: center; gap: 24px; background: #fff; border-bottom: 1px solid #eee; }
.logo { font-size: 20px; font-weight: 700; color: #e6a23c; cursor: pointer; }
.breadcrumb { flex: 1; }
.aside { background: #fff; border-right: 1px solid #eee; padding: 16px 0; }
.user-card { text-align: center; padding: 20px; border-bottom: 1px solid #f0f0f0; margin-bottom: 16px; }
.nickname { font-weight: 600; margin: 8px 0; }
.points { margin-top: 8px; color: #e6a23c; font-weight: 600; }
</style>
