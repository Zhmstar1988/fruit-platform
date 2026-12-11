import { defineStore } from 'pinia';

export interface CartItem {
  fruitId: number;
  id?: number;
  name: string;
  image?: string;
  price: number;
  quantity: number;
  stock?: number;
  selected?: boolean;
}

export const useCartStore = defineStore('cart', {
  state: () => ({ items: [] as CartItem[] }),
  persist: { paths: ['items'] },
  actions: {
    add(item: CartItem) {
      const f = this.items.find(i => i.fruitId === item.fruitId);
      if (f) f.quantity += item.quantity;
      else this.items.push({ ...item, selected: true });
    },
    updateQuantity(fruitId: number, quantity: number) {
      const f = this.items.find(i => i.fruitId === fruitId);
      if (f) f.quantity = Math.max(1, quantity);
    },
    toggleSelected(fruitId: number) {
      const f = this.items.find(i => i.fruitId === fruitId);
      if (f) f.selected = !f.selected;
    },
    selectAll(selected: boolean) {
      this.items.forEach(i => (i.selected = selected));
    },
    remove(fruitId: number) {
      this.items = this.items.filter(i => i.fruitId !== fruitId);
    },
    clear() { this.items = []; },
  },
  getters: {
    totalQuantity: (s) => s.items.filter(i => i.selected).reduce((n, i) => n + i.quantity, 0),
    totalAmount: (s) => s.items.filter(i => i.selected).reduce((n, i) => n + i.price * i.quantity, 0),
    selectedItems: (s) => s.items.filter(i => i.selected),
  },
});
