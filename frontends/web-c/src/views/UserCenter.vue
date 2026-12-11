<template>
  <div class="user-center">
    <el-row :gutter="16">
      <el-col :span="16">
        <el-card>
          <template #header>会员等级 · {{ userStore.levelName || '普通会员' }}</template>
          <div class="level-bar">
            <el-progress :percentage="levelPercent" :stroke-width="14" :color="levelColor" />
            <div class="tips">距离下一等级还差 {{ nextLevelNeed }} 成长值</div>
          </div>
          <div class="benefits">
            <el-tag v-for="b in benefits" :key="b" effect="plain" style="margin-right:6px;margin-top:6px;">{{ b }}</el-tag>
          </div>
        </el-card>

        <el-card style="margin-top:16px;">
          <template #header>我的积分（{{ userStore.points || 0 }}）</template>
          <el-alert type="info" :closable="false" show-icon>1 积分 ≈ 0.01 元，下单可抵扣；也可兑换水果/优惠券</el-alert>
          <el-row :gutter="12" style="margin-top:12px;">
            <el-col :xs="12" :sm="6" v-for="p in pointsGoods" :key="p.id">
              <div class="exchange-card">
                <img :src="p.image" :alt="p.name" />
                <div class="name">{{ p.name }}</div>
                <div class="points">{{ p.points }} 积分</div>
                <el-button size="small" type="warning" :disabled="(userStore.points||0) < p.points" @click="exchange(p)">兑换</el-button>
              </div>
            </el-col>
          </el-row>
        </el-card>
      </el-col>

      <el-col :span="8">
        <el-card>
          <template #header>快捷入口</template>
          <div class="quick">
            <router-link to="/user/orders">📦 我的订单</router-link>
            <router-link to="/cart">🛒 购物车</router-link>
            <router-link to="/user/points">🎁 积分明细</router-link>
            <router-link to="/user/address">📍 收货地址</router-link>
          </div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup lang="ts">
import { computed, ref, onMounted } from 'vue';
import { ElMessage, ElMessageBox } from 'element-plus';
import { useUserStore } from '@/stores/user';

const userStore = useUserStore();

const levelPercent = computed(() => {
  const lv = userStore.level || 0;
  return Math.min(100, lv * 25);
});
const levelColor = computed(() => {
  const lv = userStore.level || 0;
  return ['#909399', '#67c23a', '#e6a23c', '#f56c6c'][lv] || '#909399';
});
const nextLevelNeed = computed(() => {
  const lv = userStore.level || 0;
  return (lv + 1) * 100 - (userStore.points || 0);
});
const benefits = computed(() => {
  const lv = userStore.level || 0;
  const map: Record<number, string[]> = {
    0: ['生日礼包'],
    1: ['9.8折优惠', '生日礼包'],
    2: ['9.5折优惠', '专属客服', '免邮券'],
    3: ['9折优惠', '专属客服', '优先发货', '专属活动'],
  };
  return map[lv] || [];
});

const pointsGoods = ref<{ id: number; name: string; image: string; points: number }[]>([]);
async function loadGoods() {
  try {
    const res = await fetch('/api/promotion/points-goods').then((r) => r.json());
    pointsGoods.value = res.data || [];
  } catch {
    pointsGoods.value = [
      { id: 1, name: '有机苹果 500g', image: '', points: 500 },
      { id: 2, name: '进口猕猴桃 4枚', image: '', points: 800 },
      { id: 3, name: '满100减10券', image: '', points: 1000 },
      { id: 4, name: '顺丰免邮券', image: '', points: 1500 },
    ];
  }
}
async function exchange(p: any) {
  await ElMessageBox.confirm(`确认用 ${p.points} 积分兑换 ${p.name}?`, '积分兑换', { type: 'warning' });
  try {
    await fetch('/api/promotion/exchange', { method: 'POST', headers: { 'Content-Type': 'application/json' }, body: JSON.stringify({ goodsId: p.id }) });
    ElMessage.success('兑换成功');
    userStore.updateProfile({ points: (userStore.points || 0) - p.points });
  } catch {
    ElMessage.error('兑换失败，请稍后再试');
  }
}

onMounted(loadGoods);
</script>

<style scoped>
.level-bar { padding: 10px 0; }
.tips { color: #999; font-size: 12px; margin-top: 8px; }
.exchange-card { border: 1px solid #f0f0f0; border-radius: 8px; padding: 10px; text-align: center; }
.exchange-card img { width: 100px; height: 100px; object-fit: cover; border-radius: 6px; background: #fafafa; }
.exchange-card .name { margin: 6px 0; font-weight: 600; }
.exchange-card .points { color: #e6a23c; font-weight: 700; margin-bottom: 6px; }
.quick { display: grid; grid-template-columns: 1fr 1fr; gap: 8px; }
.quick a { padding: 8px; background: #fafafa; border-radius: 6px; text-align: center; color: #606266; text-decoration: none; }
.quick a:hover { background: #f0f9ff; color: #409eff; }
</style>
