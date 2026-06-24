#!/usr/bin/env bash
set -euo pipefail
rm -f src/main/java/cl/duoc/evaluacionpipeline/demo/ClaseSinPruebas.java
rmdir src/main/java/cl/duoc/evaluacionpipeline/demo 2>/dev/null || true
echo "Falla de calidad eliminada."
