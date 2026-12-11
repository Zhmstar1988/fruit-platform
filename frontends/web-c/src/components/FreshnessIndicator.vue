<template>
  <div class="freshness">
    <div class="bar">
      <div class="fill" :style="{ width: `${freshness}%` }" :class="cls"></div>
    </div>
    <span class="label" :class="cls">{{ label }}</span>
  </div>
</template>

<script setup lang="ts">
import { computed } from 'vue';
const props = withDefaults(defineProps<{ freshness?: number }>(), { freshness: 80 });

const cls = computed(() => {
  if (props.freshness >= 80) return 'fresh';
  if (props.freshness >= 50) return 'mid';
  return 'low';
});
const label = computed(() => {
  if (props.freshness >= 80) return '新鲜';
  if (props.freshness >= 50) return '一般';
  return '较久';
});
</script>

<style scoped>
.freshness { position: absolute; right: 8px; bottom: 8px; background: rgba(0,0,0,.5); color: #fff; padding: 2px 6px; border-radius: 10px; font-size: 11px; display: flex; gap: 4px; align-items: center; }
.bar { width: 40px; height: 4px; background: #333; border-radius: 2px; overflow: hidden; }
.fill { height: 100%; border-radius: 2px; }
.fill.fresh, .label.fresh { background: #67c23a; color: #fff; }
.fill.mid, .label.mid { background: #e6a23c; color: #fff; }
.fill.low, .label.low { background: #f56c6c; color: #fff; }
</style>
