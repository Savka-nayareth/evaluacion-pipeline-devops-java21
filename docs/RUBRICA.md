# Cobertura de la rúbrica

| Indicador | Implementación | Evidencias principales |
|---|---|---|
| IE1 · Monitoreo, logs, errores y disponibilidad | Actuator, Prometheus, Grafana, Kiali, logs con correlation ID y CloudWatch | Health `UP`, métricas, panel de errores, logs y Kiali |
| IE2 · Entorno orquestado en nube | Deployment, Service, EKS, Istio sidecar, probes, recursos y rollout | Nodos `Ready`, pods `2/2 Running`, servicio y acceso público |
| IE3 · Dashboard de métricas clave | Grafana y CloudWatch con cobertura, despliegue, CPU, memoria, errores, RPS y latencia | Dashboard completo con tráfico real |
| IE4 · Documentación | README, arquitectura, paso a paso, informe y checklist | Repositorio ordenado y explicaciones técnicas |
| IE5 · Cumplimiento | JaCoCo, Sonar Quality Gate, Trivy, Dependency Review, Dependabot, mTLS y auditoría Bash | Jobs de seguridad y reglas de rama |
| IE6 · Detención automática | JaCoCo 80 %, Sonar Quality Gate y Trivy con `exit-code: 1`; deploy depende de jobs anteriores | Pipeline rojo, deploy omitido y corrección posterior |

## Decisiones técnicas

- La cobertura mínima queda fijada en 80 % y se valida durante `verify`.
- El contenedor y los pods se ejecutan sin root, sin escalamiento de privilegios y con filesystem de solo lectura.
- La aplicación expone métricas estándar y métricas propias para que el dashboard incluya datos del pipeline.
- El despliegue en EKS solo comienza cuando compilación, pruebas, cobertura, auditoría y escaneo terminan correctamente.
