# Consultas de CloudWatch Logs Insights

## Errores del microservicio

```sql
fields @timestamp, @message
| filter @message like /level=ERROR/
| sort @timestamp desc
| limit 50
```

## Solicitudes con correlación

```sql
fields @timestamp, @message
| parse @message /correlationId=(?<correlationId>[^ ]+)/
| filter ispresent(correlationId)
| sort @timestamp desc
| limit 100
```

## Reinicios o fallas de pods

```sql
fields @timestamp, kubernetes.pod_name, log
| filter log like /Exception|ERROR|OutOfMemory/
| sort @timestamp desc
| limit 100
```
