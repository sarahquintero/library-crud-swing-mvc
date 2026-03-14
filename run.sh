#!/usr/bin/env bash
set -e
mkdir -p out
# compile
find src -name "*.java" > sources.txt
javac -encoding UTF-8 -d out @sources.txt
# copy resources for ServiceLoader
mkdir -p out/META-INF/services
cp -r resources/META-INF/services/* out/META-INF/services/
# run
java -cp out co.unicauca.biblioteca.app.Main
