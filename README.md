# Evaluación Pipeline DevOps · Java 21

Proyecto completo para la **Evaluación Parcial N.º 3 de Ingeniería DevOps**, reconstruido desde cero y preparado para evidenciar observabilidad, dashboards, políticas de cumplimiento y detención automática del pipeline.

## Stack

- Java 21.
- Spring Boot 3.5.15.
- Maven 3.9.11 mediante wrapper incluido.
- JUnit, MockMvc y JaCoCo con cobertura mínima del 80 %.
- Docker multi-stage y contenedor no root.
- Nginx, Prometheus y Grafana mediante Docker Compose.
- GitHub Actions, SonarQube Cloud, Trivy (bloqueo de vulnerabilidades críticas), Dependabot y Dependency Review.
- Kubernetes en AWS EKS.
- Istio, Prometheus y Kiali.
- CloudWatch Container Insights y métricas personalizadas del pipeline.

## Inicio rápido en Windows

```powershell
.\mvnw.cmd clean verify
docker compose up --build -d
```

Abrir:

- Aplicación: `http://localhost:8088`
- Prometheus: `http://localhost:9090`
- Grafana: `http://localhost:3000` (`admin` / `admin`)
- JaCoCo: `target/site/jacoco/index.html`

## Comandos principales

```bash
./mvnw clean verify
./scripts/audit-compliance.sh
docker compose up --build -d
./scripts/generate-traffic.sh http://localhost:8088 100
```

## Endpoints

| Método | Ruta | Objetivo |
|---|---|---|
| GET | `/` | Interfaz web para evidencias |
| GET | `/api/info` | Java, versión, cobertura y tiempo de despliegue |
| GET | `/api/productos` | Listar productos |
| POST | `/api/productos` | Crear producto |
| GET | `/api/productos/estado` | Estado funcional |
| GET | `/api/demo/carga` | Generar carga controlada |
| GET | `/api/demo/error` | Generar error 500 controlado |
| GET | `/actuator/health` | Disponibilidad |
| GET | `/actuator/prometheus` | Métricas Prometheus |

## Documentación incluida

1. `docs/PASO_A_PASO.md`: ejecución completa y capturas.
2. `docs/RUBRICA.md`: relación de cada archivo con IE1–IE6.
3. `docs/GITHUB_CONFIGURACION.md`: ramas, secretos y protección de `main`.
4. `docs/AWS_EKS.md`: instalación en AWS, Istio, Kiali y CloudWatch.
5. `docs/DEMO_FALLO_PIPELINE.md`: demostración del pipeline detenido.
6. `docs/INFORME_EP3_PLANTILLA.md`: estructura del informe sin redactar las reflexiones personales.
7. `docs/EVIDENCIAS.md`: lista numerada de screenshots.

## Estrategia GitFlow

- `main`: versión estable.
- `develop`: integración.
- `feature/<nombre>`: nuevas funcionalidades.
- `hotfix/<nombre>`: correcciones urgentes.

La entrega final se realiza mediante el enlace del repositorio GitHub.
