#!/usr/bin/env bash
# Compila los retos y corre el juez (Mac / Linux).
#   ./juzgar.sh        -> todos los retos
#   ./juzgar.sh 3      -> solo el reto 3
set -e
cd "$(dirname "$0")"
rm -rf out && mkdir out
if [ -f src/juez/Juez.java ]; then
  javac -encoding UTF-8 -nowarn -d out src/retos/*.java src/juez/*.java || { echo "*** NO COMPILA ***"; exit 1; }
  CP=out
else
  javac -encoding UTF-8 -nowarn -d out -cp lib/juez.jar src/retos/*.java || { echo "*** NO COMPILA ***"; exit 1; }
  CP="out:lib/juez.jar"
fi
java -Dfile.encoding=UTF-8 -Dstdout.encoding=UTF-8 -cp "$CP" juez.Juez "$@"
