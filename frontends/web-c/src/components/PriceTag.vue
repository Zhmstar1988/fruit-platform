<template>
  <div class="price-tag">
    <span class="symbol">¥</span>
    <span class="amount">{{ price.toFixed(2) }}</span>
    <span v-if="original && original > price" class="original">¥{{ original.toFixed(2) }}</span>
  </div>
</template>

<script setup lang="ts">
defineProps<{ price: number; original?: number }>();
</script>

<style scoped>
.price-tag { color: #f56c6c; display: inline-flex; align-items: baseline; gap: 2px; }
.symbol { font-size: 12px; }
.amount { font-size: 20px; font-weight: 700; }
.original { font-size: 12px; color: #999; text-decoration: line-through; margin-left: 6px; }
</style>
