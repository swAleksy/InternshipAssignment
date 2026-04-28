@echo off
set PORT=%1
if "%PORT%"=="" set PORT=8080
set PORT=%PORT%
docker compose up --build -d
echo Started on http://localhost:%PORT%