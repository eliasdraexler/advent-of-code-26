package aoc.days;

import aoc.Day;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import static java.util.stream.Collectors.counting;
import static java.util.stream.Collectors.toList;

public final class Day02 implements Day {

    String waypoints = "roygbv";
    Map<String, Integer> position = Map.of("r", 1,
            "o", 2,
            "y", 3,
            "g", 4,
            "b", 5,
            "v", 6);

    @Override
    public String part1(List<String> input) {
        int moves = 0;
        int currentPosition = 1;
        int maxPosition = 6;
        List<Integer> asPositionL = Arrays.asList(input.get(0).split("")).stream().map(position::get).toList();
        Iterator<Integer> asPosition = asPositionL.iterator();
        while(asPosition.hasNext()){
            Integer nextPosition = asPosition.next();
            if (currentPosition >= nextPosition) {
                moves += maxPosition - currentPosition;
                currentPosition = 0;
            }
            moves += nextPosition - currentPosition;
            currentPosition = nextPosition;
        }
        return moves  + "";
    }

    @Override
    public String part2(List<String> input) {
        int moves = 0;
        int currentPosition = 1;
        int maxPosition = 6;
        List<Integer> asPositionL = Arrays.asList(input.get(0).split("")).stream().map(position::get).toList();
        List<Integer> sorted = asPositionL.stream().sorted((a, b) -> Long.compare(b, a)).toList();
        long countReds = sorted.stream().filter(i -> i == 1).count();
        sorted = new ArrayList<>(sorted.stream().filter(i -> i != 1).toList());
        for (int i = 0; i < countReds; i++) {
            sorted.add(0, 1);
        }
        Iterator<Integer> asPosition = sorted.iterator();
        while(asPosition.hasNext()){
            Integer nextPosition = asPosition.next();
            if (currentPosition >= nextPosition) {
                moves += maxPosition - currentPosition;
                currentPosition = 0;
            }
            moves += nextPosition - currentPosition;
            currentPosition = nextPosition;
        }
        return moves  + "";
    }
}
