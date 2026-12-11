<template>
  <el-tag :type="tagType" :effect="effect" :size="size" round>{{ tag }}</el-tag>
</template>

<script setup lang="ts">
import { computed } from 'vue';
const props = withDefaults(defineProps<{
  tag: string;
  size?: 'large' | 'default' | 'small';
  effect?: 'light' | 'dark' | 'plain';
}>(), { size: 'default', effect: 'light' });

const map: Record<string, string> = {
  高维C: 'success', 低糖: 'warning', 低卡: 'success',
  有机: 'danger', 进口: 'info', 时令: 'warning',
};
const tagType = computed(() => map[props.tag] || 'info');
</script>
