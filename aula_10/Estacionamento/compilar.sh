#!/bin/bash
cd "$(dirname "$0")"
mkdir -p build dist
javac -encoding UTF-8 -d build src/psv/*.java && jar cfm dist/Estacionamento.jar manifest.txt -C build . && echo "Pronto: dist/Estacionamento.jar"
