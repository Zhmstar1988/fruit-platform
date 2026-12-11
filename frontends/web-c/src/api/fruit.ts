import http, { type Result } from './request';
export interface FruitVO { id: number; code: string; name: string; categoryId: number; salePrice: number; stock: number; imageUrl: string; detail: string; thumbsUp: number; isSeasonal: boolean; status: number; hotScore?: number; }
export const fruitApi = {
  list: (params?: any) => http.get<any, Result<FruitVO[]>>('/fruit/list', { params }),
  detail: (id: number) => http.get<any, Result<FruitVO>>(`/fruit/${id}`),
  hotTop: (n = 10) => http.get<any, Result<FruitVO[]>>('/fruit/hot-top', { params: { n } }),
  seasonalList: () => http.get<any, Result<FruitVO[]>>('/fruit/seasonal'),
  categoryList: (categoryId: number) => http.get<any, Result<FruitVO[]>>(`/fruit/category/${categoryId}`)
};