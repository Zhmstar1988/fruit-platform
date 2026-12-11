<script setup lang="ts">
import { onMounted, ref } from 'vue';
import { fruitApi, type FruitVO } from '@/api/fruit';
const fruits = ref<FruitVO[]>([]);
onMounted(async () => { fruits.value = (await fruitApi.list()).data; });
</script>
<template>
  <div style="padding:24px">
    <h2>🍎 新鲜水果</h2>
    <el-row :gutter="20">
      <el-col :span="6" v-for="f in fruits" :key="f.id">
        <el-card style="margin-bottom:20px">
          <img :src="f.imageUrl" style="width:100%;height:180px;object-fit:cover"/>
          <h3>{{ f.name }}</h3>
          <p style="color:#f56c6c;font-weight:bold">¥{{ (f.salePrice / 100).toFixed(2) }}</p>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>