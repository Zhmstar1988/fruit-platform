<script setup lang="ts">
import { onMounted, ref, h } from 'vue';
import { Table, Button, Space, Tag } from 'ant-design-vue';
const data = ref<any[]>([]);
onMounted(async () => {
  data.value = Array.from({ length: 20 }, (_, i) => ({
    id: i+1, code: 'F'+(1001+i), name: '水果-'+(i+1), category: '温带水果',
    price: (Math.random()*1000).toFixed(2), stock: Math.floor(Math.random()*500),
    status: i % 3 === 0 ? '下架' : '上架'
  }));
});
const cols = [
  { title: '编号', dataIndex: 'code' }, { title: '名称', dataIndex: 'name' },
  { title: '分类', dataIndex: 'category' }, { title: '价格(元)', dataIndex: 'price' },
  { title: '库存', dataIndex: 'stock' },
  { title: '状态', dataIndex: 'status', customRender: ({ text }) => h(Tag, { color: text === '上架' ? 'green' : 'red' }, () => text) },
  { title: '操作', customRender: () => h(Space, {}, { default: () => [h(Button, { type: 'link', size: 'small' }, () => '编辑'), h(Button, { type: 'link', size: 'small', danger: true }, () => '下架')] }) }
];
</script>
<template><div><Space style="margin-bottom:16px"><Button type="primary">+ 新增水果</Button></Space>
<Table :columns="cols" :data-source="data" :pagination="{ pageSize: 10 }" row-key="id" /></div></template>