# Informe Evaluación Parcial N.º 3

## Portada

- Asignatura: Ingeniería DevOps, DOY0101.
- Integrantes: completar.
- Docente: completar.
- Sección: completar.
- Fecha: completar.
- Repositorio: completar enlace.

## 1. Introducción

Describir el propósito del proyecto y el problema de observabilidad que se aborda.

## 2. Objetivos

### 2.1 Objetivo general

Demostrar la integración de observabilidad, métricas, seguridad y cumplimiento dentro de un pipeline CI/CD para un microservicio desplegado en AWS EKS.

### 2.2 Objetivos específicos

- Implementar métricas, logs y disponibilidad.
- Desplegar el microservicio en Kubernetes.
- Construir dashboards técnicos.
- Automatizar políticas de seguridad y calidad.
- Interrumpir el pipeline ante una falla crítica.

## 3. Arquitectura de la solución

Insertar el diagrama de `ARQUITECTURA.md` y explicar cada componente con palabras del equipo.

## 4. Implementación

### 4.1 Microservicio Java 21

Explicar endpoints, Actuator, métricas personalizadas y logs.

### 4.2 Pipeline CI/CD

Explicar jobs, dependencias y condiciones de despliegue.

### 4.3 Docker

Explicar multi-stage build, usuario no root y healthcheck.

### 4.4 Kubernetes e Istio

Explicar Deployment, Service, probes, recursos, sidecar, Gateway y mTLS.

### 4.5 Observabilidad

Explicar Prometheus, Grafana, Kiali y CloudWatch.

### 4.6 Cumplimiento

Explicar JaCoCo, Sonar, Trivy, auditoría, Dependabot y protección de ramas.

## 5. Evidencias

Insertar las capturas en el orden de `EVIDENCIAS.md`, con título y una explicación breve de qué demuestra cada imagen.

## 6. Demostración de falla crítica

Comparar el pipeline fallido con el pipeline corregido y explicar por qué no se ejecutó el despliegue.

## 7. Toma de decisiones técnicas

Esta sección debe ser redactada y validada por el equipo. Explicar qué decisiones se tomarían frente a alta CPU, memoria, errores, baja cobertura o vulnerabilidades.

## 8. Declaración de uso de IA

Completar `DECLARACION_IA.md` y adaptar el texto al trabajo realmente realizado.

## 9. Conclusiones y reflexiones individuales

**Cada integrante debe escribir personalmente esta sección sin apoyo de IA**, indicando aprendizaje, aporte individual, dificultades y decisiones comprendidas.
