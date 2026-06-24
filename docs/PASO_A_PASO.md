# Paso a paso de ejecución

## Fase 1 — Preparación local

1. Descomprime el ZIP.
2. Abre la carpeta completa en Visual Studio Code.
3. Confirma Java 21:

```powershell
java -version
```

4. Ejecuta:

```powershell
.\mvnw.cmd clean verify
```

5. Abre `target/site/jacoco/index.html`.
6. Toma las capturas 01–04 indicadas en `EVIDENCIAS.md`.

## Fase 2 — Docker y observabilidad local

```powershell
docker compose up --build -d
docker compose ps
```

Abre la aplicación, Prometheus y Grafana. Luego genera tráfico:

```powershell
powershell -ExecutionPolicy Bypass -File .\scripts\windows\generate-traffic.ps1
```

Presiona también **Generar error 500** desde la interfaz. Espera 30–60 segundos y revisa los paneles de errores, CPU, memoria, RPS y latencia.

## Fase 3 — GitHub

1. Crea un repositorio llamado `microservicio-devops`.
2. Inicializa Git y sube el proyecto.
3. Crea `develop` desde `main`.
4. Crea la rama `feature/ep3-observabilidad`.
5. Configura SonarQube Cloud y los secretos descritos en `GITHUB_CONFIGURACION.md`.
6. Abre un Pull Request hacia `develop`.
7. Evidencia todos los jobs en verde.
8. Configura la protección de `main`.

## Fase 4 — AWS EKS

Sigue `AWS_EKS.md`. La secuencia resumida es:

```bash
aws eks update-kubeconfig --name NOMBRE_CLUSTER --region us-east-1
kubectl get nodes
./scripts/install-istio-observability.sh
kubectl apply -k kubernetes
kubectl get pods -n devops
```

Luego publica la imagen en GHCR, déjala pública y actualiza el deployment:

```bash
kubectl -n devops set image deployment/evaluacionpipeline \
  evaluacionpipeline=ghcr.io/savka-nayareth/microservicio-devops:1.0.0
kubectl -n devops rollout status deployment/evaluacionpipeline
```

## Fase 5 — Kiali y métricas

```bash
istioctl dashboard kiali
```

En otra consola genera tráfico hacia la URL pública del Ingress Gateway. Kiali debe mostrar el tráfico, éxito, errores y mTLS.

## Fase 6 — Falla controlada

Sigue `DEMO_FALLO_PIPELINE.md` para provocar una disminución real de cobertura y demostrar que JaCoCo detiene el pipeline antes del despliegue.
