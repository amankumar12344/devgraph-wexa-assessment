# ============================================================
# DevGraph Frontend Starter
# ============================================================

# PATH refresh
$env:Path = [System.Environment]::GetEnvironmentVariable('Path','Machine') + ';' + [System.Environment]::GetEnvironmentVariable('Path','User')
Set-ExecutionPolicy -ExecutionPolicy RemoteSigned -Scope CurrentUser -Force 2>$null

Write-Host ""
Write-Host "============================================" -ForegroundColor Magenta
Write-Host "  DevGraph Frontend — Starting..." -ForegroundColor Magenta
Write-Host "============================================" -ForegroundColor Magenta
Write-Host ""
Write-Host "  URL: http://localhost:5173" -ForegroundColor Cyan
Write-Host "  (Backend localhost:8080 pe hona chahiye)" -ForegroundColor DarkGray
Write-Host "  Rok ne ke liye: Ctrl+C" -ForegroundColor DarkGray
Write-Host "============================================" -ForegroundColor Magenta
Write-Host ""

# Check node_modules
if (-not (Test-Path (Join-Path $PSScriptRoot "node_modules"))) {
    Write-Host "node_modules nahi mili — npm install chal raha hai..." -ForegroundColor Yellow
    npm install
    if ($LASTEXITCODE -ne 0) {
        Write-Host "npm install fail hua!" -ForegroundColor Red
        exit 1
    }
}

npm run dev
