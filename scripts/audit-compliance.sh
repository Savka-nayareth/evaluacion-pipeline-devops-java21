#!/usr/bin/env bash
set -euo pipefail

failures=0
pass() { printf '✅ %s\n' "$1"; }
fail() { printf '❌ %s\n' "$1"; failures=$((failures + 1)); }

DEPLOYMENT="kubernetes/02-deployment.yaml"
DOCKERFILE="Dockerfile"

if grep -Eq 'image:.*:latest([[:space:]]|$)' kubernetes/*.yaml; then
  fail "No se permite la etiqueta latest en Kubernetes"
else
  pass "Imágenes versionadas"
fi

grep -q 'runAsNonRoot: true' "$DEPLOYMENT" && pass "runAsNonRoot configurado" || fail "Falta runAsNonRoot"
grep -q 'readOnlyRootFilesystem: true' "$DEPLOYMENT" && pass "Filesystem de solo lectura" || fail "Falta readOnlyRootFilesystem"
grep -q 'allowPrivilegeEscalation: false' "$DEPLOYMENT" && pass "Escalamiento de privilegios deshabilitado" || fail "Falta bloquear escalamiento"
grep -q 'resources:' "$DEPLOYMENT" && grep -q 'limits:' "$DEPLOYMENT" && pass "Límites de recursos definidos" || fail "Faltan límites de recursos"
grep -q 'readinessProbe:' "$DEPLOYMENT" && grep -q 'livenessProbe:' "$DEPLOYMENT" && pass "Probes de salud configuradas" || fail "Faltan probes"
grep -Eq '^USER [^r].*' "$DOCKERFILE" && pass "Contenedor ejecutado sin root" || fail "Dockerfile debe usar usuario no root"

if grep -RIE --exclude-dir=.git --exclude='audit-compliance.sh' \
  '(aws_secret_access_key[[:space:]]*=|BEGIN (RSA|OPENSSH) PRIVATE KEY|github_pat_[A-Za-z0-9_]+)' \
  src kubernetes .github 2>/dev/null; then
  fail "Se detectó un posible secreto en el repositorio"
else
  pass "No se detectaron secretos evidentes"
fi

if [ "$failures" -gt 0 ]; then
  echo "Auditoría rechazada: $failures incumplimiento(s)."
  exit 1
fi

echo "Auditoría aprobada: controles de cumplimiento correctos."
