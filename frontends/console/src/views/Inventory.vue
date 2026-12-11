<template>
  <div>
    <h2 style="margin-bottom:16px;">库存管理</h2>
    <a-alert v-if="warnList.length" type="warning" :message="`${warnList.length} 项库存预警：` + warnList.map((w: any) => w.name).join('、')" show-icon style="margin-bottom:16px;" />
    <DynamicTable :columns="columns" :fetch="fetchData" />
    <a-modal v-model:open="showAdjust" title="库存调整" @ok="submitAdjust">
      <a-form :model="adjust">
        <a-form-item label="水果">{{ current?.name }}</a-form-item>
        <a-form-item label="数量 (正=入库 负=出库)"><a-input-number v-model:value="adjust.qty" :min="-99999" :max="99999" /></a-form-item>
        <a-form-item label="原因"><a-textarea v-model:value="adjust.reason" /></a-form-item>
      </a-form>
    </a-modal>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue';
import { DynamicTable } from '@/components/DynamicTable.vue';
import { inventoryApi } from '@/api';

const warnList = ref<any[]>([]);
const showAdjust = ref(false);
const current = ref<any>(null);
const adjust = ref({ qty: 0, reason: '' });

const columns = [
  { title: 'ID', dataIndex: 'id', width: 60 },
  { title: '水果', dataIndex: 'fruitName' },
  { title: 'SKU', dataIndex: 'sku' },
  { title: '总库存', dataIndex: 'stock', sorter: true },
  { title: '可用', dataIndex: 'available' },
  { title: '锁定', dataIndex: 'locked' },
  { title: '预警阈值', dataIndex: 'warnThreshold' },
  { title: '更新时间', dataIndex: 'updateTime' },
  { title: '操作', key: 'op', dataIndex: 'op' },
];

async function fetchData(p: any) {
  const res: any = await inventoryApi.list(p);
  return { list: res.data?.list ?? res.list ?? [], total: res.data?.total ?? res.total ?? 0 };
}

function openAdjust(row: any) {
  current.value = row;
  adjust.value = { qty: 0, reason: '' };
  showAdjust.value = true;
}
async function submitAdjust() {
  await inventoryApi.adjust(current.value.id, adjust.value.qty, adjust.value.reason);
  showAdjust.value = false;
}

onMounted(async () => {
  try {
    const res: any = await inventoryApi.warn();
    warnList.value = res.data || [];
  } catch {}
});
</script>
