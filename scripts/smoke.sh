#!/usr/bin/env bash
# 冒烟测试 - 所有服务 ping
set -e
HOST=${1:-http://localhost}
PORTS="8080 8081 8082 8083 8084 8085 8086 8087 8088 8089 8090 8091"
SERVICES="gateway auth user merchant fruit inventory order payment search promotion reporting ops"
pass=0; fail=0
for i in $(seq 1 12); do
  port=$(echo $PORTS | cut -d" " -f$i)
  svc=$(echo $SERVICES | cut -d" " -f$i)
  code=$(curl -s -o /dev/null -w "%{http_code}" $HOST:$port/actuator/health || echo "000")
  if [ "$code" = "200" ]; then echo "[OK] fruit-$svc:$port -> UP"; pass=$((pass+1))
  else echo "[FAIL] fruit-$svc:$port -> $code"; fail=$((fail+1)); fi
done
echo "Pass=$pass Fail=$fail"
exit $fail
