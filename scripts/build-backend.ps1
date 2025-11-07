Param(
  [switch]$SkipTests = $true
)

$ErrorActionPreference = 'Stop'

function Ensure-Command($name) {
  if (-not (Get-Command $name -ErrorAction SilentlyContinue)) {
    Write-Error "No se encontró '$name' en el PATH. Instálalo o usa Docker Compose."
  }
}

Push-Location "$PSScriptRoot/..\backend"
try {
  Ensure-Command mvn

  $mvnArgs = @('package','-q')
  if ($SkipTests) { $mvnArgs += '-DskipTests' }

  Write-Host "Compilando backend con Maven..." -ForegroundColor Cyan
  mvn @mvnArgs

  $jarPath = Join-Path (Get-Location) 'target/educacion-0.0.1-SNAPSHOT.jar'
  if (-not (Test-Path $jarPath)) {
    throw "No se generó el JAR esperado: $jarPath"
  }
  Write-Host "OK -> $jarPath" -ForegroundColor Green
}
finally {
  Pop-Location
}

