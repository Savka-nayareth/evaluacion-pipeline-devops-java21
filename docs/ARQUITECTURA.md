# Arquitectura

```mermaid
flowchart LR
    D[Desarrollador] --> G[GitHub]
    G --> A[GitHub Actions]
    A --> T[JUnit + JaCoCo]
    A --> S[SonarQube Cloud]
    A --> V[Trivy + auditoría]
    A --> C[Imagen Docker / GHCR]
    C --> E[AWS EKS]
    E --> I[Istio Ingress]
    I --> M[Microservicio Java 21]
    M --> P[Prometheus]
    P --> K[Kiali]
    P --> F[Grafana]
    E --> W[CloudWatch Container Insights]
```

## Flujo de control

1. Un Pull Request activa compilación, pruebas, cobertura, análisis y escaneos.
2. Cualquier falla crítica detiene los jobs dependientes.
3. Solo `main`, con controles aprobados, publica la imagen.
4. El despliegue actualiza EKS mediante rolling update.
5. Istio recopila telemetría de red y aplica mTLS.
6. Prometheus, Kiali, Grafana y CloudWatch permiten detectar degradación, errores y consumo de recursos.
