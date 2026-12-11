<template>
  <a-tag :color="color">{{ label }}</a-tag>
</template>

<script setup lang="ts">
import { computed } from 'vue';
const props = withDefaults(defineProps<{
  value: any;
  options?: { value: any; label: string; color?: string }[];
  map?: Record<any, string>;
  okValues?: any[];
  dangerValues?: any[];
}>(), { options: () => [], map: () => ({}), okValues: () => [1, true, 'Y', 'ON'], dangerValues: () => [0, false, 'N'] });

const matched = computed(() => props.options.find((o) => o.value === props.value));
const label = computed(() => matched.value?.label || props.map[props.value] ?? String(props.value));
const color = computed(() => {
  if (matched.value?.color) return matched.value.color;
  if (props.okValues.includes(props.value)) return 'green';
  if (props.dangerValues.includes(props.value)) return 'red';
  return 'blue';
});
</script>
