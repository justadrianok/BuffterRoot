@echo off
setlocal
cd /d "%~dp0.."
where adb >nul 2>nul
if errorlevel 1 (
  echo ADB was not found.
  echo Install Android SDK Platform-Tools:
  echo https://developer.android.com/tools/releases/platform-tools
  echo Then add the platform-tools folder to PATH and reopen this window.
  pause
  exit /b 1
)
powershell.exe -NoProfile -ExecutionPolicy Bypass -File "%~dp0quest-adb-pair.ps1"
if errorlevel 1 (
  echo.
  echo Pairing helper exited with an error.
  pause
  exit /b 1
)
endlocal
