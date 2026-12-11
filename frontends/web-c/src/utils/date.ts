import dayjs from 'dayjs';

export const date = {
  format(ts?: string | number, pattern = 'YYYY-MM-DD HH:mm'): string {
    if (!ts) return '';
    return dayjs(ts).format(pattern);
  },
  fromNow(ts?: string | number): string {
    if (!ts) return '';
    const d = dayjs(ts);
    const diff = dayjs().diff(d, 'minute');
    if (diff < 1) return '刚刚';
    if (diff < 60) return `${diff}分钟前`;
    if (diff < 60 * 24) return `${Math.floor(diff / 60)}小时前`;
    if (diff < 60 * 24 * 30) return `${Math.floor(diff / 60 / 24)}天前`;
    return d.format('YYYY-MM-DD');
  },
};
