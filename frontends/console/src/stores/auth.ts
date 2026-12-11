import { defineStore } from 'pinia';
import { adminApi } from '@/api';

export interface MenuNode {
  key: string;
  label: string;
  icon?: string;
  path?: string;
  children?: MenuNode[];
}

export const useAuthStore = defineStore('admin-auth', {
  state: () => ({
    token: '',
    username: '',
    nickname: '',
    avatar: '',
    roles: [] as string[],
    menus: [] as MenuNode[],
  }),
  persist: { paths: ['token', 'username', 'nickname', 'avatar', 'roles', 'menus'] },
  getters: { isLogin: (s) => !!s.token },
  actions: {
    async login(username: string, password: string) {
      const res = await adminApi.login(username, password);
      this.token = res.data.accessToken;
      Object.assign(this, res.data.user || {});
      this.menus = res.data.menus || [];
    },
    async fetchMenus() {
      try {
        const res = await adminApi.menus();
        this.menus = res.data || [];
      } catch {}
    },
    logout() {
      this.token = '';
      localStorage.removeItem('fruit_admin_token');
      window.location.href = '/login';
    },
  },
});
