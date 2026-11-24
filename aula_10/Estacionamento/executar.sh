#!/bin/bash
cd "$(dirname "$0")"
java -cp "dist/Estacionamento.jar:lib/*" psv.Main
