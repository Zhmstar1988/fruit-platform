<script setup lang="ts">
import { reactive } from 'vue';
import { useRouter } from 'vue-router';
import { ElMessage } from 'element-plus';
import { useUserStore } from '@/stores/user';
const form = reactive({ username: '', password: '' });
const store = useUserStore(); const router = useRouter();
const login = async () => { await store.login(form.username, form.password); ElMessage.success('登录成功'); router.push({ name: 'home' }); };
</script>
<template><el-form :model="form" @submit.prevent="login" style="max-width:360px;margin:100px auto">
  <h2>会员登录</h2>
  <el-input v-model="form.username" placeholder="账号" style="margin-bottom:12px"/>
  <el-input v-model="form.password" type="password" placeholder="密码" show-password style="margin-bottom:12px"/>
  <el-button type="primary" @click="login" style="width:100%">登录</el-button>
</el-form></template>