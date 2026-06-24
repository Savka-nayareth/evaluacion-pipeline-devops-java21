#!/usr/bin/env bash
set -euo pipefail
: "${AWS_REGION:?Debes definir AWS_REGION}"
: "${EKS_CLUSTER_NAME:?Debes definir EKS_CLUSTER_NAME}"
: "${GITHUB_REPOSITORY:?Debes definir GITHUB_REPOSITORY}"

DASHBOARD_NAME="${DASHBOARD_NAME:-EP3-DevOps-Observabilidad}"
TMP_FILE=$(mktemp)
trap 'rm -f "$TMP_FILE"' EXIT

envsubst < monitoring/cloudwatch/dashboard-template.json > "$TMP_FILE"
aws cloudwatch put-dashboard \
  --dashboard-name "$DASHBOARD_NAME" \
  --dashboard-body "file://$TMP_FILE"

echo "Dashboard $DASHBOARD_NAME creado o actualizado."
