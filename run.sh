#!/bin/bash

# Compila o projeto
echo "Compilando o projeto..."
javac -d out src/main/java/fireworks/*.java

if [ $? -eq 0 ]; then
    echo "Compilação concluída com sucesso!"
    echo "Executando o projeto..."
    echo "---------------------------"
    # Executa o projeto
    java -cp out fireworks.Main
else
    echo "Falha na compilação."
fi
