import http, { type Result } from './request';
export const authApi = {
  login: (username: string, password: string) => http.post<any, Result<{ accessToken: string; refreshToken: string }>>('/auth/login', { username, password }),
  register: (data: any) => http.post<any, Result<string>>('/auth/register', data),
  refresh: (token: string) => http.post<any, Result<{ accessToken: string }>>('/auth/refresh', { refreshToken: token }),
  logout: () => http.post<any, Result<any>>('/auth/logout')
};