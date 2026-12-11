import axios, { type AxiosInstance, type AxiosResponse } from 'axios';
import { ElMessage } from 'element-plus';
import router from '@/router';

const http: AxiosInstance = axios.create({
  baseURL: import.meta.env.VITE_API_BASE || '/api', timeout: 10000
});
http.interceptors.request.use(cfg => {
  const token = localStorage.getItem('fruit_access_token');
  if (token) cfg.headers.Authorization = `Bearer ${token}`;
  return cfg;
});
http.interceptors.response.use(
  (r: AxiosResponse) => {
    if (r.data && r.data.code !== 0) {
      ElMessage.error(r.data.message || '请求失败');
      if (r.data.code === 20001) { localStorage.clear(); router.push({ name: 'login' }); }
      return Promise.reject(r.data);
    }
    return r.data;
  },
  err => { ElMessage.error(err.message); return Promise.reject(err); }
);
export default http;
export type Result<T = any> = { code: number; message: string; data: T };