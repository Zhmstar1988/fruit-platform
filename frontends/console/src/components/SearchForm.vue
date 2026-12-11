<template>
  <a-form layout="inline" :model="form">
    <slot :form="form" />
    <a-button type="primary" @click="onSearch">查询</a-button>
    <a-button @click="onReset">重置</a-button>
  </a-form>
</template>

<script setup lang="ts">
import { reactive } from 'vue';

const props = withDefaults(defineProps<{ initial?: Record<string, any> }>(), { initial: () => ({}) });
const emit = defineEmits<{ (e: 'search', v: Record<string, any>): void; (e: 'reset'): void }>();

const form = reactive<Record<string, any>>({ ...props.initial });
function onSearch() { emit('search', { ...form }); }
function onReset() { Object.keys(form).forEach((k) => (form[k] = '')); emit('reset'); }
defineExpose({ form, search: onSearch, reset: onReset });
</script>
