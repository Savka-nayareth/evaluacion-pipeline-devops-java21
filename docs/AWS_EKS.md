# Despliegue en AWS EKS

## 1. Verificar herramientas

En AWS CloudShell:

```bash
aws --version
kubectl version --client
eksctl version
```

## 2. Usar o crear clúster

Cuando el docente ya entregue un clúster, no crees otro. Configura `kubectl`:

```bash
aws eks update-kubeconfig --name NOMBRE_CLUSTER --region us-east-1
kubectl get nodes
```

Si debes crearlo y la cuenta educativa lo permite:

```bash
eksctl create cluster \
  --name devops-ep3 \
  --region us-east-1 \
  --nodes 2 \
  --node-type t3.medium \
  --managed
```

EKS genera costos mientras el clúster y los nodos permanezcan activos. Elimina los recursos después de finalizar la evidencia cuando el docente lo autorice.

## 3. Instalar Istio, Prometheus y Kiali

```bash
chmod +x scripts/install-istio-observability.sh
./scripts/install-istio-observability.sh
kubectl get pods -n istio-system
```

## 4. Desplegar

```bash
kubectl apply -k kubernetes
kubectl get pods -n devops -w
```

Cada pod debe mostrar `2/2`, porque incluye la aplicación y el sidecar Envoy.

## 5. Acceso público

```bash
kubectl get svc istio-ingressgateway -n istio-system
```

Copia el valor `EXTERNAL-IP` o hostname y ábrelo en el navegador.

## 6. Kiali

```bash
istioctl dashboard kiali
```

Selecciona el namespace `devops`, genera tráfico y activa las vistas de tráfico, errores, latencia y seguridad.

## 7. CloudWatch

La alternativa recomendada para EKS es **Container Insights** mediante el add-on de observabilidad. La cuenta debe tener permisos IAM suficientes. Después de habilitarlo, crea el dashboard:

```bash
export AWS_REGION=us-east-1
export EKS_CLUSTER_NAME=NOMBRE_CLUSTER
export GITHUB_REPOSITORY=Savka-nayareth/microservicio-devops
chmod +x scripts/create-cloudwatch-dashboard.sh
./scripts/create-cloudwatch-dashboard.sh
```

Si AWS Academy bloquea el add-on o IAM, documenta el mensaje y utiliza Prometheus, Grafana y Kiali como evidencia principal de observabilidad.

## 8. Limpieza

```bash
kubectl delete -k kubernetes
istioctl uninstall --purge -y
```

El clúster completo solo se elimina cuando ya no se necesite:

```bash
eksctl delete cluster --name devops-ep3 --region us-east-1
```
