#!/usr/bin/env bash
set -euo pipefail
ISTIO_VERSION="${ISTIO_VERSION:-1.30.1}"
WORK_DIR="${WORK_DIR:-$HOME/istio-install}"
mkdir -p "$WORK_DIR"
cd "$WORK_DIR"

if [ ! -d "istio-$ISTIO_VERSION" ]; then
  curl -L https://istio.io/downloadIstio | ISTIO_VERSION="$ISTIO_VERSION" sh -
fi
export PATH="$WORK_DIR/istio-$ISTIO_VERSION/bin:$PATH"

istioctl install --set profile=demo \
  --set values.pilot.resources.requests.cpu=100m \
  --set values.pilot.resources.requests.memory=256Mi \
  --set values.global.proxy.resources.requests.cpu=50m \
  --set values.global.proxy.resources.requests.memory=128Mi \
  -y

kubectl apply -f "$WORK_DIR/istio-$ISTIO_VERSION/samples/addons/prometheus.yaml"
kubectl apply -f "$WORK_DIR/istio-$ISTIO_VERSION/samples/addons/kiali.yaml"

kubectl rollout status deployment/istiod -n istio-system --timeout=5m
kubectl rollout status deployment/prometheus -n istio-system --timeout=5m
kubectl rollout status deployment/kiali -n istio-system --timeout=5m
kubectl get pods -n istio-system

echo "Istio, Prometheus y Kiali instalados."
echo "Acceso seguro a Kiali: istioctl dashboard kiali"
