#!/usr/bin/env bash
# 本地一键启动 (Docker Compose + Maven)
set -e
cd "$(dirname "$0")/.."

echo "[1/3] 启动基础设施 (Docker Compose)..."
cd infra/docker
docker compose up -d
echo "[2/3] 等待基础设施就绪..."
sleep 60
echo "[3/3] 编译并启动所有微服务..."
cd ../..
mvn -B clean package -DskipTests -T 1C
for svc in gateway auth user merchant fruit inventory order payment search promotion reporting ops; do
  echo "启动 fruit-$svc ..."
  (cd apps/$svc && nohup mvn spring-boot:run > ../../../logs/$svc.log 2>&1 &)
done
echo "所有服务已在后台启动，日志在 logs/ 目录"
