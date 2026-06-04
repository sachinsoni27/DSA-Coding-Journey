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

REM Push to the repository
git push origin main

echo.
echo Commit and push completed!
echo.
pause
