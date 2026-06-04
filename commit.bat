@echo off
REM Commit and Push to GitHub
echo.
echo Starting git commit and push...
echo.

REM Add all changes
git add .

REM Commit with a message (you can customize this)
set /p commit_msg="Enter commit message (or press Enter for default): "
if "%commit_msg%"=="" set commit_msg=Update DSA Coding Journey

git commit -m "%commit_msg%"

REM Pull latest remote changes before pushing (prevents rejection errors)
git pull origin main --rebase
if %errorlevel% neq 0 (
    echo.
    echo ERROR: Pull/rebase failed. Please resolve conflicts manually.
    echo.
    pause
    exit /b 1
)

REM Push to the repository
git push origin main

echo.
echo Commit and push completed!
echo.
pause
