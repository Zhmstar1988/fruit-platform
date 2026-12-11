<template>
  <div class="checkout">
    <h2>确认订单</h2>
    <el-card>
      <template #header>收货地址</template>
      <el-radio-group v-model="addressId">
        <el-radio v-for="a in addresses" :key="a.id" :value="a.id" style="margin-right:24px;">
          {{ a.name }} {{ a.phone }} {{ a.province }}{{ a.city }}{{ a.detail }}
        </el-radio>
      </el-radio-group>
    </el-card>
    <el-card style="margin-top:16px;">
      <template #header>商品清单</template>
      <el-table :data="cartStore.selectedItems">
        <el-table-column prop="name" label="水果" />
        <el-table-column prop="price" label="单价">
          <template #default="{ row }">¥{{ row.price.toFixed(2) }}</template>
        </el-table-column>
        <el-table-column prop="quantity" label="数量" />
        <el-table-column label="小计">
          <template #default="{ row }">¥{{ (row.price * row.quantity).toFixed(2) }}</template>
        </el-table-column>
      </el-table>
    </el-card>
    <el-card style="margin-top:16px;">
      <template #header>优惠与配送</template>
      <el-form label-width="100px">
        <el-form-item label="优惠券">
          <el-select v-model="couponId" placeholder="选择可用优惠券" style="width:320px;">
            <el-option v-for="c in coupons" :key="c.id" :value="c.id" :label="`${c.name} -${c.discount}元`" />
          </el-select>
        </el-form-item>
        <el-form-item label="配送方式">
          <el-radio-group v-model="shipping">
            <el-radio value="express">顺丰空运</el-radio>
            <el-radio value="fresh">当日达（+5元）</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="备注">
          <el-input v-model="remark" placeholder="如需特殊包装请告知" />
        </el-form-item>
      </el-form>
    </el-card>
    <div class="footer-bar">
      <span>共 {{ cartStore.totalQuantity }} 件商品，应付</span>
      <span class="pay">¥{{ (total + (shipping === 'fresh' ? 5 : 0) - discount).toFixed(2) }}</span>
      <el-button type="primary" size="large" :loading="submitting" :disabled="!addressId" @click="submitOrder">提交订单</el-button>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, computed, onMounted } from 'vue';
import { useRouter } from 'vue-router';
import { ElMessage } from 'element-plus';
import { useCartStore } from '@/stores/cart';
import { orderApi } from '@/api/order';

const cartStore = useCartStore();
const router = useRouter();

const addressId = ref<number | null>(null);
const couponId = ref<number | null>(null);
const shipping = ref<'express' | 'fresh'>('express');
const remark = ref('');
const submitting = ref(false);
const addresses = ref<any[]>([]);
const coupons = ref<any[]>([]);

const total = computed(() => cartStore.totalAmount);
const discount = computed(() => {
  const c = coupons.value.find((c) => c.id === couponId.value);
  return c ? Number(c.discount) : 0;
});

async function submitOrder() {
  if (!cartStore.selectedItems.length) return ElMessage.warning('请选择商品');
  submitting.value = true;
  try {
    const res = await orderApi.create({
      addressId: addressId.value,
      couponId: couponId.value,
      shipping: shipping.value,
      remark: remark.value,
      items: cartStore.selectedItems.map((i) => ({ fruitId: i.fruitId, quantity: i.quantity })),
    });
    ElMessage.success('下单成功');
    cartStore.clear();
    router.push(`/order/pay/${res.data.orderId}`);
  } finally { submitting.value = false; }
}

onMounted(async () => {
  try { addresses.value = await orderApi.addresses(); } catch {}
  try { coupons.value = await orderApi.coupons(); } catch {}
  if (addresses.value[0]) addressId.value = addresses.value[0].id;
});
</script>

<style scoped>
.checkout { max-width: 960px; margin: 0 auto; padding: 16px; }
.footer-bar { position: sticky; bottom: 0; background: #fff; padding: 16px; border-top: 1px solid #eee; display: flex; gap: 16px; align-items: center; justify-content: flex-end; margin-top: 16px; }
.pay { font-size: 24px; color: #f56c6c; font-weight: 700; }
</style>
