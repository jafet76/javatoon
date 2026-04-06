@echo off
echo --- PROYECTO JAVATOON ---
echo Compilando codigo...
javac src\*.java
if %errorlevel% neq 0 (
    echo Error al compilar el codigo.
    pause
    exit /b %errorlevel%
)
echo Ejecutando juego...
echo.
java -cp src Main
echo.
pause
