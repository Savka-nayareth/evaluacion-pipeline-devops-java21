param(
    [string]$BaseUrl = "http://localhost:8088",
    [int]$Requests = 60
)

for ($i = 1; $i -le $Requests; $i++) {
    Invoke-RestMethod "$BaseUrl/api/productos" | Out-Null
    Invoke-RestMethod "$BaseUrl/api/demo/carga?iteraciones=50000" | Out-Null
    if ($i % 10 -eq 0) {
        try { Invoke-RestMethod "$BaseUrl/api/demo/error" | Out-Null } catch { }
    }
    Start-Sleep -Milliseconds 200
}
Write-Host "Tráfico generado contra $BaseUrl"
