@echo off
REM ==========================================================
REM  Compila los retos y corre el juez.
REM    juzgar.bat          -> todos los retos
REM    juzgar.bat 3        -> solo el reto 3
REM    juzgar.bat 1 4 6    -> retos 1, 4 y 6
REM ==========================================================
setlocal
cd /d "%~dp0"
chcp 65001 >nul

if exist out rmdir /s /q out
mkdir out

if exist "src\juez\Juez.java" (
    javac -encoding UTF-8 -nowarn -d out src\retos\*.java src\juez\*.java
    if errorlevel 1 goto :error
    set "CP=out"
) else (
    javac -encoding UTF-8 -nowarn -d out -cp lib\juez.jar src\retos\*.java
    if errorlevel 1 goto :error
    set "CP=out;lib\juez.jar"
)

java -Dfile.encoding=UTF-8 -Dstdout.encoding=UTF-8 -Dstderr.encoding=UTF-8 -cp "%CP%" juez.Juez %*
exit /b 0

:error
echo.
echo  *** NO COMPILA. Arregla los errores de compilacion de arriba y vuelve a intentar. ***
echo  *** Recuerda: no se pueden cambiar las firmas publicas que usa el juez.          ***
exit /b 1
