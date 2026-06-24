#!/usr/bin/env bash
set -euo pipefail
FILE="src/main/java/cl/duoc/evaluacionpipeline/demo/ClaseSinPruebas.java"
mkdir -p "$(dirname "$FILE")"
cat > "$FILE" <<'JAVA'
package cl.duoc.evaluacionpipeline.demo;

public class ClaseSinPruebas {
    public int evaluar(int valor) {
        if (valor < 0) return -1;
        if (valor == 0) return 0;
        if (valor < 10) return 1;
        if (valor < 20) return 2;
        if (valor < 30) return 3;
        if (valor < 40) return 4;
        if (valor < 50) return 5;
        if (valor < 60) return 6;
        if (valor < 70) return 7;
        if (valor < 80) return 8;
        if (valor < 90) return 9;
        return 10;
    }
}
JAVA

echo "Falla de calidad creada en $FILE"
echo "Haz commit y push en una rama feature/demo-falla-calidad para evidenciar el bloqueo por JaCoCo."
