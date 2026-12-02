package aoc.days;

import aoc.Day;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public final class Day01 implements Day {
    @Override
    public String part1(List<String> input) {
        Map<String, Long> map = input.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        Stream<Map.Entry<String, Long>> entries = map.entrySet().stream().sorted((a, b) -> Long.compare(b.getValue(), a.getValue()));
        Optional<Integer> result = entries.limit(3).map(Map.Entry::getKey).map(Integer::parseInt).reduce((a, b) -> a * b);
        return result.get().toString();
    }

    @Override
    public String part2(List<String> input) {
        Map<String, Long> map = input.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        Stream<Map.Entry<String, Long>> entries = map.entrySet().stream().sorted((a, b) -> Long.compare(a.getValue(), b.getValue()));
        Optional<Integer> result = entries.limit(3).map(Map.Entry::getKey).map(Integer::parseInt).reduce((a, b) -> a * b);
        return result.get().toString();
    }
}
