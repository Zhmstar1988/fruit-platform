<template>
  <el-card class="fruit-card" shadow="hover" @click="$emit('click', fruit)">
    <div class="image-wrap">
      <img :src="fruit.image" :alt="fruit.name" loading="lazy" />
      <div v-if="fruit.season" class="season-badge">{{ fruit.season }}</div>
    </div>
    <div class="info">
      <div class="name">{{ fruit.name }}</div>
      <div class="desc">{{ fruit.description }}</div>
      <div class="bottom">
        <span class="price"><span class="sym">¥</span>{{ fruit.price.toFixed(2) }}</span>
        <el-button size="small" type="primary" @click.stop="$emit('add', fruit)">加购</el-button>
      </div>
    </div>
  </el-card>
</template>

<script setup lang="ts">
export interface FruitBrief {
  id: number;
  name: string;
  image: string;
  description?: string;
  price: number;
  season?: string;
}
defineProps<{ fruit: FruitBrief }>();
defineEmits<{ (e: 'click', f: FruitBrief): void; (e: 'add', f: FruitBrief): void }>();
</script>

<style scoped>
.fruit-card { cursor: pointer; transition: transform .2s; }
.fruit-card:hover { transform: translateY(-4px); }
.image-wrap { position: relative; aspect-ratio: 4/3; overflow: hidden; border-radius: 6px; }
.image-wrap img { width: 100%; height: 100%; object-fit: cover; }
.season-badge { position: absolute; top: 6px; left: 6px; background: #e6a23c; color: #fff; font-size: 12px; padding: 2px 8px; border-radius: 10px; }
.name { font-weight: 600; margin-top: 8px; }
.desc { color: #999; font-size: 12px; height: 16px; overflow: hidden; margin-top: 4px; }
.bottom { display: flex; justify-content: space-between; align-items: center; margin-top: 8px; }
.price { color: #f56c6c; font-weight: 700; font-size: 18px; }
.price .sym { font-size: 12px; }
</style>
