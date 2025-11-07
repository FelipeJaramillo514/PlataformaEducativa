Param(
  [string]$EnvFile = "$PSScriptRoot/..\.env",
  [string]$Profile = "prod"
)

$ErrorActionPreference = 'Stop'

function Load-DotEnv($path) {
  if (-not (Test-Path $path)) { return }
  Get-Content $path | ForEach-Object {
    $line = $_.Trim()
    if (-not $line) { return }
    if ($line.StartsWith('#')) { return }
    $kv = $line -split '=',2
    if ($kv.Count -eq 2) {
      $key = $kv[0].Trim()
      $val = $kv[1].Trim()
      [Environment]::SetEnvironmentVariable($key, $val, 'Process') | Out-Null
    }
  }
}

function Ensure-Java() {
  if (-not (Get-Command java -ErrorAction SilentlyContinue)) {
    Write-Error "No se encontró 'java' en el PATH. Asegúrate de tener JDK instalado."
  }
}

Load-DotEnv $EnvFile
Ensure-Java

$DefaultPort = '8080'
$env:PORT = if ($env:PORT) { $env:PORT } else { $DefaultPort }
$env:DB_URL = if ($env:DB_URL) { $env:DB_URL } else { 'jdbc:postgresql://localhost:5432/educacion' }
$env:DB_USER = if ($env:DB_USER) { $env:DB_USER } else { 'postgres' }
$env:DB_PASSWORD = if ($env:DB_PASSWORD) { $env:DB_PASSWORD } else { 'postgres' }
$env:JWT_SECRET = if ($env:JWT_SECRET) { $env:JWT_SECRET } else { 'ZmFrZV9zZWNyZXRfZm9yX2Rldg==' }

$jarPath = Join-Path "$PSScriptRoot/..\backend\target" 'educacion-0.0.1-SNAPSHOT.jar'
if (-not (Test-Path $jarPath)) {
  Write-Host "No existe el JAR. Intentando compilar..." -ForegroundColor Yellow
  & "$PSScriptRoot/build-backend.ps1"
}

if (-not (Test-Path $jarPath)) {
  Write-Error "No se encontró el JAR en $jarPath. Verifica la compilación."
}

Write-Host "Iniciando backend en puerto $($env:PORT) con perfil '$Profile'..." -ForegroundColor Cyan
Push-Location "$PSScriptRoot/..\backend"
try {
  $jvmArgs = @(
    "-Dserver.port=$($env:PORT)",
    "-Dspring.profiles.active=$Profile"
  )
  & java @jvmArgs -jar $jarPath
}
finally {
  Pop-Location
}

