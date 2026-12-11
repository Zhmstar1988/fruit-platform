<template>
  <span v-if="season" class="season-badge" :class="seasonClass">{{ season }}</span>
</template>

<script setup lang="ts">
import { computed } from 'vue';
const props = defineProps<{ season: string }>();
const seasonClass = computed(() => {
  const s = props.season || '';
  if (s.includes('春')) return 'spring';
  if (s.includes('夏')) return 'summer';
  if (s.includes('秋')) return 'autumn';
  if (s.includes('冬')) return 'winter';
  return 'default';
});
</script>

<style scoped>
.season-badge {
  position: absolute; top: 8px; left: 8px; padding: 2px 8px;
  font-size: 12px; border-radius: 10px; color: #fff; font-weight: 600;
}
.spring { background: linear-gradient(90deg,#67c23a,#95d475); }
.summer { background: linear-gradient(90deg,#e6a23c,#f0c78a); }
.autumn { background: linear-gradient(90deg,#b88230,#d4a15a); }
.winter { background: linear-gradient(90deg,#409eff,#79bbff); }
.default { background: #909399; }
</style>
