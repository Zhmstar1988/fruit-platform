import { defineStore } from 'pinia';
import { authApi } from '@/api/auth';

export const useUserStore = defineStore('user', {
  state: () => ({
    token: '',
    refreshToken: '',
    userId: 0,
    username: '',
    nickname: '',
    avatar: '',
    level: 0,
    levelName: '',
    points: 0,
    phone: '',
  }),
  persist: { paths: ['token', 'refreshToken', 'userId', 'username', 'nickname', 'avatar', 'level', 'levelName', 'points'] },
  getters: {
    isLogin: (s) => !!s.token,
  },
  actions: {
    async login(username: string, password: string) {
      const res = await authApi.login(username, password);
      this.token = res.data.accessToken;
      this.refreshToken = res.data.refreshToken;
      Object.assign(this, res.data.user || {});
    },
    logout() {
      this.token = ''; this.refreshToken = '';
      this.userId = 0; this.username = ''; this.nickname = '';
      this.avatar = ''; this.level = 0; this.levelName = ''; this.points = 0;
      localStorage.clear();
    },
    updateProfile(data: Partial<typeof this>) {
      Object.assign(this, data);
    },
  },
});
