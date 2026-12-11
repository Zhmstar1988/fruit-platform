import request from './request';

export interface CartItem {
  id: number;
  fruitId: number;
  fruitName: string;
  image: string;
  price: number;
  quantity: number;
  selected: boolean;
  stock: number;
}

export const cartApi = {
  list: () => request.get<CartItem[]>('/cart/list'),
  add: (fruitId: number, quantity: number) => request.post('/cart/add', { fruitId, quantity }),
  update: (id: number, quantity: number) => request.put(`/cart/${id}`, { quantity }),
  remove: (id: number) => request.delete(`/cart/${id}`),
  select: (id: number, selected: boolean) => request.put(`/cart/${id}/select`, { selected }),
  selectAll: (selected: boolean) => request.put('/cart/select-all', { selected }),
  clear: () => request.delete('/cart/clear'),
  count: () => request.get<number>('/cart/count'),
};
