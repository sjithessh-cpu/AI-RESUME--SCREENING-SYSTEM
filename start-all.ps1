# AI Resume Screening System - PowerShell Startup Script

Write-Host "============================================" -ForegroundColor Cyan
Write-Host "AI Resume Screening System - Startup Script" -ForegroundColor Cyan
Write-Host "============================================" -ForegroundColor Cyan
Write-Host ""

# Step 1: Check MySQL
Write-Host "[1/4] Checking MySQL connection..." -ForegroundColor Yellow
try {
    mysql -u root -p -e "CREATE DATABASE IF NOT EXISTS resume_screening_db;"
    Write-Host "✓ MySQL database ready!" -ForegroundColor Green
} catch {
    Write-Host "✗ ERROR: MySQL connection failed!" -ForegroundColor Red
    Write-Host "Please ensure MySQL is running." -ForegroundColor Red
    Read-Host "Press Enter to exit"
    exit 1
}
Write-Host ""

# Step 2: Start Backend
Write-Host "[2/4] Starting Spring Boot Backend..." -ForegroundColor Yellow
Start-Process powershell -ArgumentList "-NoExit", "-Command", "cd backend; mvn spring-boot:run"
Start-Sleep -Seconds 15
Write-Host "✓ Backend starting on http://localhost:8080" -ForegroundColor Green
Write-Host ""

# Step 3: Start ML Service
Write-Host "[3/4] Starting Python ML Service..." -ForegroundColor Yellow
Start-Process powershell -ArgumentList "-NoExit", "-Command", "cd ml-service; python app.py"
Start-Sleep -Seconds 10
Write-Host "✓ ML Service starting on http://localhost:5000" -ForegroundColor Green
Write-Host ""

# Step 4: Start Frontend
Write-Host "[4/4] Starting React Frontend..." -ForegroundColor Yellow
Start-Process powershell -ArgumentList "-NoExit", "-Command", "npm start"
Write-Host "✓ Frontend starting on http://localhost:3000" -ForegroundColor Green
Write-Host ""

Write-Host "============================================" -ForegroundColor Cyan
Write-Host "All services are starting!" -ForegroundColor Green
Write-Host "============================================" -ForegroundColor Cyan
Write-Host "Backend API:  http://localhost:8080" -ForegroundColor White
Write-Host "ML Service:   http://localhost:5000" -ForegroundColor White
Write-Host "Frontend:     http://localhost:3000" -ForegroundColor White
Write-Host "============================================" -ForegroundColor Cyan
Write-Host ""
Write-Host "Press Ctrl+C in each window to stop services" -ForegroundColor Yellow
