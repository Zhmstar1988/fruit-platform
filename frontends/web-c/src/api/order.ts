import http, { type Result } from './request';
export interface OrderVO { id: number; orderNo: string; status: number; totalAmount: number; quantity: number; fruitName: string; createTime: string; payTime?: string; }
export const orderApi = {
  create: (data: any) => http.post<any, Result<OrderVO>>('/order/create', data),
  list: (params?: any) => http.get<any, Result<OrderVO[]>>('/order/list', { params }),
  detail: (orderNo: string) => http.get<any, Result<OrderVO>>(`/order/${orderNo}`),
  cancel: (orderNo: string) => http.post<any, Result<any>>(`/order/${orderNo}/cancel`),
  pay: (orderNo: string, channel: string) => http.post<any, Result<{ payUrl: string }>>('/payment/create', { orderNo, channel })
};