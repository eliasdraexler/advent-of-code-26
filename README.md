# Advent of Code 2026 — Java

Daily puzzle solutions using Java 21 or newer, with no runtime dependencies.

## Run a solution

Save your Day 1 input as `inputs/day01.txt`, then run:

```sh
./run.sh 1
```

Or supply an input file explicitly:

```sh
./run.sh 1 examples/day01.txt
```

The example file is an empty placeholder; paste the puzzle's sample input there.
The runner prints both answers. Day 1 currently returns `Not implemented yet`.
Input lines are passed to each part unchanged, including blank lines.

## Add a day

1. Copy `src/main/java/aoc/days/Day01.java` to `Day02.java` and rename the class.
2. Implement `part1` and `part2`, returning each answer as a string.
3. Import the class and add `case 2 -> new Day02();` to the switch in `Main.java`.
4. Save your personal input as `inputs/day02.txt` and run `./run.sh 2`.

Personal inputs are ignored by Git. Keep sample inputs in `examples/`.
The input list is immutable; make a copy if your solution needs to modify it.

## IDE and Maven

Open `pom.xml` as a Maven project in IntelliJ IDEA and select a JDK version of
21 or newer. You can run `aoc.Main` with program arguments such as
`1 examples/day01.txt`, using the project root as the working directory.

If Maven is installed, compile with `mvn compile`, then run:

```sh
java -cp target/classes aoc.Main 1 examples/day01.txt
```

The `run.sh` script needs only the JDK; Maven is optional.
