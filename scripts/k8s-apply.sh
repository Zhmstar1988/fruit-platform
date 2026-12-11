#!/usr/bin/env bash
# K8s 一键部署
set -e
cd "$(dirname "$0")/.."
ENV=${1:-staging}
echo ">>> Deploying to $ENV ..."
helm upgrade --install fruit-platform deploy/helm/fruit-platform \
  -f deploy/helm/fruit-platform/values/$ENV.yaml \
  --set global.imageTag=${IMAGE_TAG:-latest} \
  --namespace fruit-platform-$ENV --create-namespace --wait
echo ">>> Done. Pods:"
kubectl get pods -n fruit-platform-$ENV | grep fruit
