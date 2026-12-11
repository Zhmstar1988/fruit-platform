export const format = {
  truncate(s: string, len = 30): string {
    if (!s) return '';
    return s.length > len ? s.slice(0, len) + '...' : s;
  },
  maskPhone(phone: string): string {
    if (!phone || phone.length < 7) return phone;
    return phone.slice(0, 3) + '****' + phone.slice(-4);
  },
  firstChar(s: string): string {
    return (s || 'U').slice(0, 1).toUpperCase();
  },
};
