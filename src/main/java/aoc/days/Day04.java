package aoc.days;

import aoc.Day;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public final class Day04 implements Day {


    @Override
    public String part1(List<String> input) {
        int patternLength = 0;

        for (String line : input) {
            String pattern = "";
            String[] list = line.split("");

            if (Arrays.stream(list).allMatch(a -> a.equals("?"))) {
                patternLength++;
                continue;
            }
            for (String current : list) {
                pattern += current;
                if (matches(line, pattern)) {
                    patternLength += pattern.length();
                    System.out.println(pattern);
                    break;
                }
            }
        }
        return patternLength + "";
    }

    boolean matches(String input, String pattern) {
        int length = input.length();
        List<String> possibleValues = Stream.of(input.split("")).filter(a -> !a.equals("?")).distinct().toList();
        long numberofWildcards = Stream.of(input.split("")).filter(a -> a.equals("?")).count();
        if (numberofWildcards == length) {
            return false;
        }

        List<String> permutations = createPermutations(numberofWildcards, possibleValues);
        String newPattern = pattern;
        if (!input.contains("?")) {
            if (input.equals(newPattern)) {
                return true;
            }
        }
        for (String permutation : permutations) {
            String replacedPattern = newPattern;
            String newInput = input;
            for (String a : permutation.split("")) {
                replacedPattern = replacedPattern.replaceFirst("\\?", a);
                newInput = newInput.replaceFirst("\\?", a);
            }
            while (replacedPattern.length() < length) {
                replacedPattern += replacedPattern;
            }
            replacedPattern = replacedPattern.substring(0, length);

            if (newInput.equals(replacedPattern)) {
                return true;
            }
        }
        return false;
    }

    private List<String> createPermutations(long numberofWildcards, List<String> possibleValues) {
        List<String> permutations = List.of("");
        for (long i = 0; i < numberofWildcards; i++) {
            List<String> next = new ArrayList<>();
            for (String prefix : permutations) {
                for (String value : possibleValues) {
                    next.add(prefix + value);
                }
            }
            permutations = next;
        }
        return permutations;
    }


    @Override
    public String part2(List<String> input) {
        int patternLength = 0;

        String line = String.join("", input);
        String pattern = "";
        String[] list = line.split("");

        if (Arrays.stream(list).allMatch(a -> a.equals("?"))) {
            patternLength++;
        }
        for (String current : list) {
            pattern += current;
            if (matches(line, pattern)) {
                patternLength += pattern.length();
                System.out.println(pattern);
                break;
            }
        }
        return patternLength + "";
    }
}
