# Configuración de GitHub

## Variables del repositorio

En **Settings → Secrets and variables → Actions → Variables**:

| Variable | Valor de ejemplo |
|---|---|
| `SONAR_ENABLED` | `true` |
| `SONAR_PROJECT_KEY` | clave entregada por SonarQube Cloud |
| `SONAR_ORGANIZATION` | organización de SonarQube Cloud |
| `AWS_DEPLOY_ENABLED` | `true` solo cuando AWS esté preparado |
| `AWS_REGION` | `us-east-1` |
| `EKS_CLUSTER_NAME` | nombre real del clúster |

## Secrets

- `SONAR_TOKEN`
- `AWS_ACCESS_KEY_ID`
- `AWS_SECRET_ACCESS_KEY`
- `AWS_SESSION_TOKEN` para AWS Academy

Las credenciales de AWS Academy expiran y deben actualizarse antes de ejecutar el job de despliegue.

## GHCR

Después de que el workflow publique la imagen:

1. Abre el paquete en el perfil de GitHub.
2. En **Package settings**, cambia la visibilidad a **Public**.
3. Confirma que EKS puede descargarla sin `ImagePullBackOff`.

## Protección de `main`

Crea un Ruleset o Branch Protection Rule con:

- Require a pull request before merging.
- Require approvals: 1.
- Require status checks to pass.
- Selecciona los checks de compilación, auditoría, contenedor y Dependency Review.
- Require branches to be up to date.
- Block force pushes.
- Block deletions.

## Flujo sugerido

```bash
git checkout -b develop
git push -u origin develop
git checkout -b feature/ep3-observabilidad
git add .
git commit -m "feat: incorpora observabilidad y cumplimiento"
git push -u origin feature/ep3-observabilidad
```
