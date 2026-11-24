@echo off
if not exist build mkdir build
if not exist dist mkdir dist
javac -encoding UTF-8 -d build src\psv\*.java || goto :erro
jar cfm dist\Estacionamento.jar manifest.txt -C build .
echo Pronto: dist\Estacionamento.jar
goto :fim
:erro
echo Erro na compilacao.
:fim
pause
