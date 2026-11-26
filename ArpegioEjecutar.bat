@echo off
title Arpegio - Videojuego 2D
echo ===================================================
echo             Compilando e Iniciando Arpegio
echo ===================================================

if not exist bin (
    echo Creando directorio bin...
    mkdir bin
)

echo Compilando codigo fuente Java...
javac -encoding UTF-8 -d bin -sourcepath src src/vista/VentanaPrincipal.java

if %errorlevel% neq 0 (
    echo.
    echo [ERROR] Ocurrio un error al compilar el proyecto.
    echo Verifique que el JDK de Java este instalado y configurado en el PATH.
    echo.
    pause
    exit /b %errorlevel%
)

echo Compilacion exitosa. Iniciando el juego...
start "" javaw -cp bin vista.VentanaPrincipal
exit
