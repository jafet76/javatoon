#!/bin/zsh
# Cambiar al directorio donde está guardado este script
cd "$(dirname "$0")"

export PATH="/opt/homebrew/opt/openjdk/bin:$PATH"
echo "--- PROYECTO JAVATOON ---"
echo "Compilando código..."
javac src/*.java
if [ $? -eq 0 ]; then
  echo "Ejecutando juego..."
  echo ""
  java -cp src Main
else
  echo "Error al compilar el código."
fi
echo ""
echo "Presiona Enter para cerrar esta ventana..."
read
