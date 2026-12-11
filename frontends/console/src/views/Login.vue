<template>
  <div class="login-wrap">
    <div class="login-box">
      <h2>🍎 飘香水果 管理后台</h2>
      <a-form :model="form" layout="vertical" @finish="onSubmit">
        <a-form-item name="username" :rules="[{ required: true, message: '请输入用户名' }]">
          <a-input v-model:value="form.username" placeholder="用户名" size="large" />
        </a-form-item>
        <a-form-item name="password" :rules="[{ required: true, message: '请输入密码' }]">
          <a-input-password v-model:value="form.password" placeholder="密码" size="large" />
        </a-form-item>
        <a-button type="primary" html-type="submit" size="large" block :loading="loading">登录</a-button>
      </a-form>
    </div>
  </div>
</template>

<script setup lang="ts">
import { reactive, ref } from 'vue';
import { useRouter, useRoute } from 'vue-router';
import { message } from 'ant-design-vue';
import { useAuthStore } from '@/stores/auth';

const router = useRouter();
const route = useRoute();
const store = useAuthStore();

const form = reactive({ username: 'admin', password: 'admin123' });
const loading = ref(false);

async function onSubmit() {
  loading.value = true;
  try {
    await store.login(form.username, form.password);
    message.success('登录成功');
    const redirect = (route.query.redirect as string) || '/dashboard';
    router.replace(redirect);
  } finally { loading.value = false; }
}
</script>

<style scoped>
.login-wrap { min-height: 100vh; display: flex; align-items: center; justify-content: center; background: linear-gradient(135deg,#fff,#ffe4b5); }
.login-box { width: 420px; padding: 40px; background: #fff; border-radius: 12px; box-shadow: 0 8px 32px rgba(0,0,0,.1); }
.login-box h2 { text-align: center; margin-bottom: 24px; }
</style>
