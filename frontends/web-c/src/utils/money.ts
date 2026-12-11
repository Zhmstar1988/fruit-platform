export const money = {
  format(v: number, digits = 2): string {
    if (v == null) return '0.00';
    return Number(v).toFixed(digits);
  },
  withYuan(v: number): string {
    return `¥${money.format(v)}`;
  },
  sum(list: { price: number; quantity?: number }[]): number {
    return list.reduce((s, i) => s + i.price * (i.quantity || 1), 0);
  },
};
