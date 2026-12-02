#!/usr/bin/env sh
set -eu

# Run from the project directory so default input paths work consistently.
cd "$(CDPATH= cd -- "$(dirname -- "$0")" && pwd)"

mkdir -p target/classes
find src/main/java -name '*.java' -print > target/sources.txt
javac --release 21 -encoding UTF-8 -d target/classes @target/sources.txt
exec java -cp target/classes aoc.Main "$@"
