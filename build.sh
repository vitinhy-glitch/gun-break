#!/bin/bash
echo "🚀 Iniciando build do FF Xit Core..."

# Limpa builds anteriores
./gradlew clean

# Compila o APK
./gradlew assembleDebug --stacktrace

if [ $? -eq 0 ]; then
    echo "✅ Build concluído com sucesso!"
    echo "📂 APK encontrado em: app/build/outputs/apk/debug/"
else
    echo "❌ Erro no build."
    exit 1
fi
