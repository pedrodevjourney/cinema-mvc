#!/bin/bash

# Script para executar a aplicação Swing localmente (SEM servidor)

echo "=========================================="
echo "Executando Sistema de Cinema (Local)"
echo "=========================================="
echo ""
echo "Este script executa a aplicação Swing localmente."
echo "NÃO é necessário instalar ou configurar servidor!"
echo ""

cd "$(dirname "$0")"

# Verifica se o Maven está instalado
if ! command -v mvn &> /dev/null; then
    echo "ERRO: Maven não encontrado!"
    echo "Instale o Maven: https://maven.apache.org/download.cgi"
    exit 1
fi

# Verifica se o Java está instalado
if ! command -v java &> /dev/null; then
    echo "ERRO: Java não encontrado!"
    echo "Instale o Java 11 ou superior"
    exit 1
fi

echo "Compilando o projeto..."
mvn clean compile

if [ $? -ne 0 ]; then
    echo "ERRO: Falha ao compilar o projeto!"
    exit 1
fi

echo ""
echo "Iniciando a aplicação..."
echo "=========================================="
mvn exec:java

