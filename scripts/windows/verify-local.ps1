$ErrorActionPreference = "Stop"
.\mvnw.cmd -B -ntp clean verify
bash .\scripts\audit-compliance.sh
docker compose config | Out-Null
Write-Host "Validación local completada."
