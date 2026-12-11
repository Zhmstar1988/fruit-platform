# 压测

## k6 脚本

```javascript
import http from 'k6/http';
import { check, sleep } from 'k6';

export const options = {
  thresholds: {
    http_req_duration: ['p(95)<200'],
    http_req_failed: ['rate<0.01'],
  },
  scenarios: {
    browse: { executor: 'ramping-vus', startVUs: 0, stages: [
      { duration: '2m', target: 1000 },
      { duration: '5m', target: 5000 },
      { duration: '3m', target: 10000 },
    ]},
  },
};

export default function () {
  http.get(`${__ENV.BASE_URL}/api/fruit/list`);
  sleep(Math.random() * 0.5);
}
```

## 压测目标

| 接口 | 目标 QPS |
|------|---------|
| 水果列表 | 50000 |
| 搜索 | 20000 |
| 下单 | 5000 |
| 秒杀 | 10000 |
