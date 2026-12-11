import request from './request';

export interface PageResult<T> {
  list: T[];
  total: number;
  page: number;
  size: number;
}

export const adminApi = {
  login: (username: string, password: string) => request.post('/auth/login', { username, password }),
  logout: () => request.post('/auth/logout'),
  menus: () => request.get('/ops/menus'),
  me: () => request.get('/auth/me'),
};

export const fruitAdminApi = {
  list: (params: any) => request.get('/fruit/page', { params }),
  detail: (id: number) => request.get(`/fruit/${id}`),
  create: (data: any) => request.post('/fruit', data),
  update: (id: number, data: any) => request.put(`/fruit/${id}`, data),
  remove: (id: number) => request.delete(`/fruit/${id}`),
  onSale: (id: number, on: boolean) => request.put(`/fruit/${id}/sale`, { on }),
};

export const categoryAdminApi = {
  tree: () => request.get('/category/tree'),
  save: (data: any) => request.post('/category', data),
  remove: (id: number) => request.delete(`/category/${id}`),
};

export const orderAdminApi = {
  list: (params: any) => request.get('/order/page', { params }),
  detail: (id: string) => request.get(`/order/${id}`),
  deliver: (id: string, data: any) => request.post(`/order/${id}/deliver`, data),
  refund: (id: string, reason: string) => request.post(`/order/${id}/refund`, { reason }),
};

export const merchantAdminApi = {
  list: (params: any) => request.get('/merchant/page', { params }),
  save: (data: any) => request.post('/merchant', data),
  approve: (id: number, ok: boolean) => request.put(`/merchant/${id}/approve`, { ok }),
};

export const inventoryApi = {
  list: (params: any) => request.get('/inventory/page', { params }),
  adjust: (fruitId: number, qty: number, reason: string) =>
    request.post('/inventory/adjust', { fruitId, qty, reason }),
  warn: () => request.get('/inventory/warn'),
};

export const reportApi = {
  daily: (date: string) => request.get('/report/daily', { params: { date } }),
  trend: (days = 7) => request.get('/report/trend', { params: { days } }),
  category: () => request.get('/report/category'),
};

export const promotionApi = {
  coupons: (params?: any) => request.get('/promotion/coupon/page', { params }),
  couponSave: (data: any) => request.post('/promotion/coupon', data),
  seckills: (params?: any) => request.get('/promotion/seckill/page', { params }),
  seckillSave: (data: any) => request.post('/promotion/seckill', data),
};

export const auditApi = {
  list: (params: any) => request.get('/ops/audit', { params }),
};
