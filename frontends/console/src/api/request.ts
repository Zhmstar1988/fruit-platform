import axios, { type AxiosInstance, type AxiosRequestConfig } from 'axios';
import { message } from 'ant-design-vue';

const instance: AxiosInstance = axios.create({
  baseURL: import.meta.env.VITE_API_BASE_URL || '/admin',
  timeout: 15000,
});

instance.interceptors.request.use((config) => {
  const token = localStorage.getItem('fruit_admin_token');
  if (token) config.headers.Authorization = `Bearer ${token}`;
  return config;
});

instance.interceptors.response.use(
  (r) => {
    const body = r.data;
    if (body && body.code !== undefined && body.code !== 0 && body.code !== 200) {
      message.error(body.msg || body.message || '请求失败');
      return Promise.reject(body);
    }
    return body;
  },
  (e) => {
    if (e.response?.status === 401) {
      localStorage.removeItem('fruit_admin_token');
      window.location.href = '/login';
    }
    message.error(e.message || '网络错误');
    return Promise.reject(e);
  },
);

export default {
  get<T = any>(url: string, config?: AxiosRequestConfig): Promise<T> {
    return instance.get(url, config);
  },
  post<T = any>(url: string, data?: any, config?: AxiosRequestConfig): Promise<T> {
    return instance.post(url, data, config);
  },
  put<T = any>(url: string, data?: any, config?: AxiosRequestConfig): Promise<T> {
    return instance.put(url, data, config);
  },
  delete<T = any>(url: string, config?: AxiosRequestConfig): Promise<T> {
    return instance.delete(url, config);
  },
};
