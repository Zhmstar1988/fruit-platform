<template>
  <el-container class="main-layout">
    <el-header class="header">
      <div class="logo">🍎 飘香水果</div>
      <el-menu :default-active="activeMenu" mode="horizontal" router class="menu">
        <el-menu-item index="/">首页</el-menu-item>
        <el-menu-item index="/fruits">水果大全</el-menu-item>
        <el-menu-item index="/flash-sale">限时秒杀</el-menu-item>
        <el-menu-item index="/promotion">会员活动</el-menu-item>
      </el-menu>
      <div class="right">
        <el-badge :value="cartCount" :hidden="cartCount === 0" class="cart-badge">
          <el-button link type="primary" @click="$router.push('/cart')">🛒 购物车</el-button>
        </el-badge>
        <template v-if="userStore.token">
          <el-button link @click="$router.push('/user')">{{ userStore.nickname || '会员中心' }}</el-button>
          <el-button link type="danger" @click="userStore.logout()">退出</el-button>
        </template>
        <template v-else>
          <el-button link type="primary" @click="$router.push('/login')">登录</el-button>
          <el-button link @click="$router.push('/register')">注册</el-button>
        </template>
      </div>
    </el-header>
    <el-main>
      <router-view v-slot="{ Component }">
        <transition name="fade" mode="out-in">
          <component :is="Component" />
        </transition>
      </router-view>
    </el-main>
    <el-footer class="footer">© 2026 飘香水果 · 新鲜直达 每一粒</el-footer>
  </el-container>
</template>

<script setup lang="ts">
import { computed } from 'vue';
import { useRoute } from 'vue-router';
import { useCartStore } from '@/stores/cart';
import { useUserStore } from '@/stores/user';

const route = useRoute();
const cartStore = useCartStore();
const userStore = useUserStore();

const activeMenu = computed(() => route.path);
const cartCount = computed(() => cartStore.totalQuantity);
</script>

<style scoped>
.main-layout { min-height: 100vh; }
.header { display: flex; align-items: center; gap: 24px; border-bottom: 1px solid #eee; background: #fff; }
.logo { font-size: 20px; font-weight: 700; color: #e6a23c; }
.menu { flex: 1; border-bottom: none; }
.right { display: flex; gap: 12px; align-items: center; }
.cart-badge { margin-right: 16px; }
.footer { text-align: center; color: #999; }
.fade-enter-active, .fade-leave-active { transition: opacity .2s; }
.fade-enter-from, .fade-leave-to { opacity: 0; }
</style>
