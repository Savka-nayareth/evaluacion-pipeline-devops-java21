#!/usr/bin/env bash
set -euo pipefail
IMAGE="${1:?Uso: ./scripts/deploy-eks.sh <imagen-versionada>}"
COVERAGE="${BUILD_COVERAGE_PERCENT:-0}"
START=$(date +%s)

kubectl apply -k kubernetes
kubectl -n devops set image deployment/evaluacionpipeline evaluacionpipeline="$IMAGE"
kubectl -n devops set env deployment/evaluacionpipeline BUILD_COVERAGE_PERCENT="$COVERAGE"
kubectl -n devops rollout status deployment/evaluacionpipeline --timeout=5m

DURATION=$(( $(date +%s) - START ))
kubectl -n devops set env deployment/evaluacionpipeline DEPLOYMENT_DURATION_SECONDS="$DURATION"
kubectl -n devops rollout status deployment/evaluacionpipeline --timeout=5m

kubectl get pods,svc -n devops
kubectl get gateway,virtualservice,peerauthentication -n devops
printf 'Despliegue completado en %s segundos.\n' "$DURATION"
