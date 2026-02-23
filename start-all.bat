@echo off
echo ============================================
echo AI Resume Screening System - Startup Script
echo ============================================
echo.

echo [1/4] Checking MySQL connection...
mysql -u root -p -e "CREATE DATABASE IF NOT EXISTS resume_screening_db; USE resume_screening_db;"
if %ERRORLEVEL% NEQ 0 (
    echo ERROR: MySQL connection failed!
    echo Please ensure MySQL is running and credentials are correct.
    pause
    exit /b 1
)
echo MySQL database ready!
echo.

echo [2/4] Starting Spring Boot Backend...
start "Spring Boot Backend" cmd /k "cd backend && mvn spring-boot:run"
timeout /t 15 /nobreak
echo.

echo [3/4] Starting Python ML Service...
start "ML Service" cmd /k "cd ml-service && python app.py"
timeout /t 10 /nobreak
echo.

echo [4/4] Starting React Frontend...
start "React Frontend" cmd /k "npm start"
echo.

echo ============================================
echo All services starting...
echo ============================================
echo Backend API: http://localhost:8080
echo ML Service: http://localhost:5000
echo Frontend: http://localhost:3000
echo ============================================
echo.
echo Press any key to stop all services...
pause

taskkill /FI "WINDOWTITLE eq Spring Boot Backend*" /F
taskkill /FI "WINDOWTITLE eq ML Service*" /F
taskkill /FI "WINDOWTITLE eq React Frontend*" /F

echo All services stopped.
pause
