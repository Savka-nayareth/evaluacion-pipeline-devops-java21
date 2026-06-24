#!/usr/bin/env bash
set -euo pipefail
BASE_URL="${1:-http://localhost:8088}"
REQUESTS="${2:-60}"

for i in $(seq 1 "$REQUESTS"); do
  curl -fsS "$BASE_URL/api/productos" >/dev/null
  curl -fsS "$BASE_URL/api/demo/carga?iteraciones=50000" >/dev/null
  if (( i % 10 == 0 )); then
    curl -sS "$BASE_URL/api/demo/error" >/dev/null || true
  fi
  sleep 0.2
done

echo "Tráfico generado contra $BASE_URL"
