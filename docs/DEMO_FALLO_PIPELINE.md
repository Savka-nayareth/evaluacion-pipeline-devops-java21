# Demostración de detención automática

Esta demostración produce una falla real de calidad: agrega código sin pruebas y reduce la cobertura bajo el 80 %.

## 1. Crear rama

```bash
git checkout develop
git pull
git checkout -b feature/demo-falla-calidad
```

## 2. Crear el código sin pruebas

```bash
./scripts/create-quality-failure.sh
git add .
git commit -m "test: demuestra bloqueo por cobertura"
git push -u origin feature/demo-falla-calidad
```

## 3. Abrir Pull Request

El job **Compilar, probar y validar cobertura** debe terminar en rojo por la regla de JaCoCo. Los jobs dependientes, incluido el despliegue, no deben ejecutarse.

Captura:

- Mensaje de cobertura insuficiente.
- Pipeline rojo.
- Merge bloqueado.
- Job de despliegue omitido.

## 4. Corregir

```bash
./scripts/revert-quality-failure.sh
git add -A
git commit -m "fix: restaura cumplimiento de cobertura"
git push
```

La nueva ejecución debe quedar verde. Esto evidencia IE6 sin introducir una vulnerabilidad real en la versión final.
