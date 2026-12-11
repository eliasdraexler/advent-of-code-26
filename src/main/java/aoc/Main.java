package aoc;

import aoc.days.Day01;
import aoc.days.Day02;
import aoc.days.Day03;
import aoc.days.Day04;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public final class Main {
    private Main() {
    }

    public static void main(String[] args) {
        if (args.length < 1 || args.length > 3) {
            fail("Usage: ./run.sh <day> <part> [input-file]");
        }

        try {
            int dayNumber = Integer.parseInt(args[0]);
            if (dayNumber < 1 || dayNumber > 25) {
                throw new IllegalArgumentException("Day must be between 1 and 25.");
            }

            Day day = switch (dayNumber) {
                case 1 -> new Day01();
                case 2 -> new Day02();
                case 3 -> new Day03();
                case 4 -> new Day04();
                // Add each new day here, e.g. case 2 -> new Day02();
                default -> throw new IllegalArgumentException(
                        "Day " + dayNumber + " has no implementation yet.");
            };

            if (args.length == 3) {

            }
            Integer part = args.length == 3
                    ? Integer.parseInt(args[1])
                    : null;

            Path inputPath = args.length == 3
                    ? Path.of(args[2])
                    : Path.of("inputs", "day%02d.txt".formatted(dayNumber));
            List<String> input = List.copyOf(Files.readAllLines(inputPath, StandardCharsets.UTF_8));

            System.out.printf("Day %02d%n", dayNumber);
            if (part == null) {
                System.out.println("Part 1: " + day.part1(input));
                System.out.println("Part 2: " + day.part2(input));
            } else if (part == 1) {
                System.out.println("Part 1: " + day.part1(input));
            } else if (part == 2) {
                System.out.println("Part 2: " + day.part2(input));
            }
        } catch (NumberFormatException e) {
            fail("Day must be an integer between 1 and 25.");
        } catch (IllegalArgumentException e) {
            fail(e.getMessage());
        } catch (IOException e) {
            fail("Cannot read input: " + e.getMessage()
                    + ". Create the input file or pass its path as the second argument.");
        }
    }

    private static void fail(String message) {
        System.err.println(message);
        System.exit(1);
    }
}
