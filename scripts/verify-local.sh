#!/usr/bin/env bash
set -euo pipefail
chmod +x mvnw scripts/*.sh
./mvnw -B -ntp clean verify
./scripts/audit-compliance.sh
docker compose config >/dev/null
echo "Validación local completada."
