@echo off
REM Script para executar a aplicação Swing localmente (SEM servidor) - Windows

echo ==========================================
echo Executando Sistema de Cinema (Local)
echo ==========================================
echo.
echo Este script executa a aplicação Swing localmente.
echo NAO e necessario instalar ou configurar servidor!
echo.

cd /d "%~dp0"

REM Verifica se o Maven está instalado
where mvn >nul 2>&1
if %ERRORLEVEL% NEQ 0 (
    echo ERRO: Maven nao encontrado!
    echo Instale o Maven: https://maven.apache.org/download.cgi
    pause
    exit /b 1
)

REM Verifica se o Java está instalado
where java >nul 2>&1
if %ERRORLEVEL% NEQ 0 (
    echo ERRO: Java nao encontrado!
    echo Instale o Java 11 ou superior
    pause
    exit /b 1
)

echo Compilando o projeto...
call mvn clean compile

if %ERRORLEVEL% NEQ 0 (
    echo ERRO: Falha ao compilar o projeto!
    pause
    exit /b 1
)

echo.
echo Iniciando a aplicacao...
echo ==========================================
call mvn exec:java

pause

