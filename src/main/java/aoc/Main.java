package aoc;

import aoc.days.Day01;
import aoc.days.Day02;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public final class Main {
    private Main() {
    }

    public static void main(String[] args) {
        if (args.length < 1 || args.length > 2) {
            fail("Usage: ./run.sh <day> [input-file]");
        }

        try {
            int dayNumber = Integer.parseInt(args[0]);
            if (dayNumber < 1 || dayNumber > 25) {
                throw new IllegalArgumentException("Day must be between 1 and 25.");
            }

            Day day = switch (dayNumber) {
                case 1 -> new Day01();
                case 2 -> new Day02();
                // Add each new day here, e.g. case 2 -> new Day02();
                default -> throw new IllegalArgumentException(
                        "Day " + dayNumber + " has no implementation yet.");
            };

            Path inputPath = args.length == 2
                    ? Path.of(args[1])
                    : Path.of("inputs", "day%02d.txt".formatted(dayNumber));
            List<String> input = List.copyOf(Files.readAllLines(inputPath, StandardCharsets.UTF_8));

            System.out.printf("Day %02d%n", dayNumber);
            System.out.println("Part 1: " + day.part1(input));
            System.out.println("Part 2: " + day.part2(input));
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
