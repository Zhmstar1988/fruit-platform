<template>
  <a-timeline>
    <a-timeline-item v-for="(item, i) in items" :key="i" :color="item.color || 'blue'">
      <div class="title">{{ item.title }}</div>
      <div class="time">{{ item.time }}</div>
      <div v-if="item.desc" class="desc">{{ item.desc }}</div>
    </a-timeline-item>
  </a-timeline>
</template>

<script setup lang="ts">
withDefaults(defineProps<{
  items: { title: string; time?: string; desc?: string; color?: string }[];
}>(), { items: () => [] });
</script>

<style scoped>
.title { font-weight: 600; }
.time { color: #999; font-size: 12px; }
.desc { color: #666; margin-top: 2px; }
</style>
