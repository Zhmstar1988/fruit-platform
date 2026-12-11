# 部署指南

## 本地开发 (Docker Compose + Maven)

```bash
# 1. 启动基础设施
cd infra/docker
docker compose up -d

# 2. 等待就绪 (~60s)
docker compose ps

# 3. 编译打包
cd ../..
mvn clean package -DskipTests -T 1C

# 4. 启动所有服务
./scripts/deploy-local.sh
```

## K8s Staging 环境

```bash
# 前置: kubectl + helm + argocd 已安装 + K8s 集群可达

# 1. 部署基础设施
helm install fruit-platform-infra deploy/helm/fruit-platform-infra -f values/staging.yaml

# 2. 部署应用
helm upgrade --install fruit-platform deploy/helm/fruit-platform   -f deploy/helm/fruit-platform/values/staging.yaml   --set global.imageTag=$(git rev-parse --short HEAD)   --namespace fruit-platform-staging --create-namespace --wait

# 3. Istio
istioctl install --set profile=minimal
kubectl label namespace fruit-platform-staging istio-injection=enabled

# 4. 验证
./scripts/smoke.sh http://staging.fruit-platform.example.com
```

## Istio 配置

```bash
# 安装 operator
kubectl apply -f deploy/istio/istio-operator.yaml

# 流量治理
kubectl apply -f deploy/istio/traffic/
kubectl apply -f deploy/istio/networking/
kubectl apply -f deploy/istio/security/
```

## ArgoCD GitOps

```bash
kubectl apply -f deploy/argocd/fruit-platform.yaml
argocd app sync fruit-platform
```

## 常见问题排查

| 现象 | 可能原因 | 排查 |
|------|---------|------|
| Gateway 路由 404 | Nacos 服务未注册 | curl Nacos API |
| Seata AT 回滚失败 | undo_log 表缺失 | 检查各库 undo_log |
| Redis Lua 报错 | Cluster 不支持某些命令 | 用 EVALSHA |
| Feign 超时 | Sentinel 熔断 | 看 Sentinel Dashboard |
| ES 写入失败 | IK 插件未装 | es-plugin list |

## 紧急停服

```bash
# Ops 服务 /api/ops/shutdown-all 紧急熔断所有非核心接口
curl -X POST http://fruit-ops:8091/api/ops/shutdown-all \
  -H "Authorization: Bearer $ADMIN_TOKEN" \
  -d '{"reason":"maintenance","services":["*"],"except":["gateway","auth"]}'
```
