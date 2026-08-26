# ============================================================
# DevGraph Backend Starter
# .env file se automatically credentials load karta hai
# ============================================================

# PATH refresh — ensures all tools (java, node, etc.) are available
$env:Path = [System.Environment]::GetEnvironmentVariable('Path','Machine') + ';' + [System.Environment]::GetEnvironmentVariable('Path','User')

# PowerShell execution policy fix
Set-ExecutionPolicy -ExecutionPolicy RemoteSigned -Scope CurrentUser -Force 2>$null

Write-Host ""
Write-Host "============================================" -ForegroundColor Cyan
Write-Host "  DevGraph Backend — Starting..." -ForegroundColor Cyan
Write-Host "============================================" -ForegroundColor Cyan
Write-Host ""

# .env file read karo
$envFile = Join-Path $PSScriptRoot ".env"

if (-not (Test-Path $envFile)) {
    Write-Host "ERROR: .env file nahi mili!" -ForegroundColor Red
    Write-Host "Path: $envFile" -ForegroundColor Yellow
    Write-Host "Pehle .env file mein apna COGNODB_URI aur COGNODB_PASSWORD daalo." -ForegroundColor Yellow
    exit 1
}

# Parse .env file
Get-Content $envFile | ForEach-Object {
    $line = $_.Trim()
    # Skip comments and empty lines
    if ($line -and -not $line.StartsWith('#')) {
        $parts = $line.Split('=', 2)
        if ($parts.Length -eq 2) {
            $key   = $parts[0].Trim()
            $value = $parts[1].Trim()
            [System.Environment]::SetEnvironmentVariable($key, $value, 'Process')
            if ($key -eq 'COGNODB_PASSWORD') {
                Write-Host "  $key = ****" -ForegroundColor DarkGray
            } else {
                Write-Host "  $key = $value" -ForegroundColor DarkGray
            }
        }
    }
}

# Validate required vars
$required = @('COGNODB_URI', 'COGNODB_USERNAME', 'COGNODB_PASSWORD')
$missing = $required | Where-Object { 
    $val = [System.Environment]::GetEnvironmentVariable($_, 'Process')
    -not $val -or $val -like '*YAHAN*'
}

if ($missing.Count -gt 0) {
    Write-Host ""
    Write-Host "ERROR: Ye variables .env mein fill nahi kiye:" -ForegroundColor Red
    $missing | ForEach-Object { Write-Host "  - $_" -ForegroundColor Yellow }
    Write-Host ""
    Write-Host "Pehle .env file open karo aur apna CognoDB URI + Password daalo!" -ForegroundColor Yellow
    exit 1
}

Write-Host ""
Write-Host "Credentials loaded. Backend start ho raha hai..." -ForegroundColor Green
Write-Host ""
Write-Host "  API:    http://localhost:8080/api" -ForegroundColor Cyan
Write-Host "  Health: http://localhost:8080/api/health" -ForegroundColor Cyan
Write-Host ""
Write-Host "Rok ne ke liye: Ctrl+C" -ForegroundColor DarkGray
Write-Host "============================================" -ForegroundColor Cyan
Write-Host ""

# Maven Wrapper use karo (apna Maven download kar lega automatically)
.\mvnw.cmd spring-boot:run
