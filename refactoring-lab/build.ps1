#!/usr/bin/env pwsh

Write-Host "=== Building Refactoring Lab ===" -ForegroundColor Cyan

$buildPath = "bin\main"

# Create bin directory
New-Item -ItemType Directory -Force -Path $buildPath | Out-Null

# Compile main source (includes tests)
Write-Host "Compiling source..." -ForegroundColor Yellow
javac -d $buildPath "src\main\java\com\example\refactoring\*.java"

if ($LASTEXITCODE -ne 0) {
    Write-Host "Compilation failed!" -ForegroundColor Red
    exit 1
}

# Run app
Write-Host "`n=== Running Tests ===" -ForegroundColor Cyan
java -cp "$buildPath" com.example.refactoring.App

Write-Host "`nBuild completed successfully!" -ForegroundColor Green
