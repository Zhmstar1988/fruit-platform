<script setup lang="ts">
import { onMounted, ref } from 'vue';
import { fruitApi, type FruitVO } from '@/api/fruit';
const top = ref<FruitVO[]>([]);
onMounted(async () => { top.value = (await fruitApi.hotTop(10)).data; });
</script>
<template><div style="padding:16px;background:#fff;margin-bottom:16px;border-radius:8px">
  <h3>🔥 热门水果 Top 10</h3>
  <el-tag v-for="(f,i) in top" :key="f.id" style="margin-right:8px;margin-bottom:8px">
    Top{{ i+1 }} {{ f.name }} ({{ f.thumbsUp }} 赞)
  </el-tag>
</div></template>