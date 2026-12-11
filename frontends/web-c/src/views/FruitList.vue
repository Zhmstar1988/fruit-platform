<template>
  <div class="fruit-list">
    <el-input v-model="keyword" placeholder="搜索水果..." clearable style="max-width:360px;margin-bottom:16px;">
      <template #prefix>🔍</template>
    </el-input>
    <div class="filters">
      <el-tag v-for="c in categories" :key="c.id" :type="catId === c.id ? 'primary' : 'info'" class="cat-tag" effect="plain" @click="pickCat(c.id)">{{ c.name }}</el-tag>
    </div>
    <el-row :gutter="16" v-loading="loading">
      <el-col :xs="12" :sm="8" :md="6" v-for="f in fruits" :key="f.id">
        <FruitCard :fruit="f" @click="goDetail" @add="handleAdd" />
      </el-col>
    </el-row>
    <el-empty v-if="!loading && !fruits.length" description="暂无水果" />
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue';
import { useRouter } from 'vue-router';
import { ElMessage } from 'element-plus';
import { FruitCard } from '@/components/FruitCard.vue';
import { fruitApi, type FruitBrief } from '@/api/fruit';
import { useCartStore } from '@/stores/cart';

const router = useRouter();
const cartStore = useCartStore();
const keyword = ref('');
const catId = ref<number | null>(null);
const loading = ref(false);
const fruits = ref<FruitBrief[]>([]);
const categories = ref<{ id: number; name: string }[]>([]);

async function load() {
  loading.value = true;
  try {
    const data = await fruitApi.list({ keyword: keyword.value, categoryId: catId.value });
    fruits.value = data || [];
  } finally { loading.value = false; }
}

function pickCat(id: number | null) { catId.value = id; load(); }

function goDetail(f: FruitBrief) { router.push(`/fruit/${f.id}`); }
function handleAdd(f: FruitBrief) {
  cartStore.add({ fruitId: f.id, name: f.name, price: f.price, quantity: 1 });
  ElMessage.success('已加入购物车');
}

onMounted(async () => {
  try { categories.value = await fruitApi.categories(); } catch {}
  load();
});
</script>

<style scoped>
.filters { margin-bottom: 12px; }
.cat-tag { margin-right: 8px; cursor: pointer; }
</style>
