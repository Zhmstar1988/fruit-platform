#!/usr/bin/env bash
# Helm 一键安装 (dev/staging/prod)
set -e
ENV=${1:-dev}
cd "$(dirname "$0")/.."
helm upgrade --install fruit-platform deploy/helm/fruit-platform \
  -f deploy/helm/fruit-platform/values/$ENV.yaml \
  --set global.imageRegistry=${REGISTRY:-docker.io} \
  --set global.imageTag=${IMAGE_TAG:-latest} \
  --namespace fruit-platform-$ENV --create-namespace --wait
echo "Helm install [$ENV] complete."
helm list -n fruit-platform-$ENV
