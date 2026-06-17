@echo off
chcp 65001 >nul
title 银行储蓄管理系统

cd /d "%~dp0\backend"

set OUT_DIR=out\production\AtmSystem

if not exist "%OUT_DIR%\com\it\BankSavingsSystem.class" (
    echo 正在编译项目...
    if not exist "%OUT_DIR%" mkdir "%OUT_DIR%"
    
    javac -encoding UTF-8 -d "%OUT_DIR%" src\com\it\*.java
    if errorlevel 1 (
        echo 编译失败！
        pause
        exit /b 1
    )
    
    javac -encoding UTF-8 -cp "%OUT_DIR%" -d "%OUT_DIR%" src\com\it\test\*.java
    if errorlevel 1 (
        echo 测试代码编译失败！
        pause
        exit /b 1
    )
    
    echo 编译完成！
)

echo 启动银行储蓄管理系统...
java -Dfile.encoding=UTF-8 -cp "%OUT_DIR%" com.it.BankSavingsSystem

pause
