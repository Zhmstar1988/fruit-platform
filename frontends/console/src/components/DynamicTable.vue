<template>
  <a-table
    :columns="columns"
    :data-source="data"
    :loading="loading"
    :pagination="pagination"
    :row-key="rowKey"
    v-bind="$attrs"
    @change="handleChange"
  >
    <template #bodyCell="{ column, record, index }">
      <slot :name="column.dataIndex as string" :record="record" :index="index" />
    </template>
  </a-table>
</template>

<script setup lang="ts">
import { ref, watch } from 'vue';

const props = withDefaults(defineProps<{
  columns: any[];
  fetch: (params: { page: number; size: number; [k: string]: any }) => Promise<{ list: any[]; total: number }>;
  rowKey?: string;
  initialQuery?: Record<string, any>;
}>(), { rowKey: 'id', initialQuery: () => ({}) });

const loading = ref(false);
const data = ref<any[]>([]);
const pagination = ref({ current: 1, pageSize: 20, total: 0, showSizeChanger: true });
const query = ref<Record<string, any>>({ ...props.initialQuery });

async function load() {
  loading.value = true;
  try {
    const res = await props.fetch({
      page: pagination.value.current,
      size: pagination.value.pageSize,
      ...query.value,
    });
    data.value = res.list;
    pagination.value.total = res.total;
  } finally { loading.value = false; }
}
function handleChange(pag: any) {
  pagination.value.current = pag.current;
  pagination.value.pageSize = pag.pageSize;
  load();
}
function refresh(q?: Record<string, any>) {
  if (q) { query.value = q; pagination.value.current = 1; }
  load();
}
watch(() => props.fetch, load, { immediate: true });
defineExpose({ refresh, load });
</script>
