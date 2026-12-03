package aoc.days;

import aoc.Day;

import java.util.List;

public final class Day03 implements Day {


    @Override
    public String part1(List<String> input) {
        String[][] treeMap = input.stream().map(s -> s.split("")).toArray(String[][]::new);
        int result = 0;
        for (int i = 0; i < treeMap.length; i++) {
            String[] row = treeMap[i];
            for (int j = 0; j < row.length; j++) {
                System.out.print(row[j]);
                String currentPlace = row[j];
                if (currentPlace.equals("#")) {
                    for (int findNextX = j + 1; findNextX < row.length; findNextX++) {
                        Integer nextXInRow = null;
                        if (row[findNextX].equals("#")) {
                            nextXInRow = findNextX;
                            if (nextXInRow != null) {
                                var steps = nextXInRow - j;
                                if (treeMap.length > i + steps &&
                                        treeMap[i + steps][j].equals("#") &&
                                        treeMap[i + steps][nextXInRow].equals("#")) {
                                    result++;
                                } else {
                                    nextXInRow = null;
                                }
                            }
                        }
                    }
                }
            }
            System.out.println();
        }
        return result + "";
    }

    @Override
    public String part2(List<String> input) {
        String[][] treeMap = input.stream().map(s -> s.split("")).toArray(String[][]::new);
        int result = 0;
        for (int i = 0; i < treeMap.length; i++) {
            String[] row = treeMap[i];
            for (int j = 0; j < row.length; j++) {
                String currentPlace = row[j];
                if (currentPlace.equals("#")) {
                    for (int rowIdx = i; rowIdx < treeMap.length; rowIdx++) {
                        int currentRowStartPosition = j + 1;
                        for (int findNextInRow = currentRowStartPosition; findNextInRow < row.length; findNextInRow++) {
                            Integer rowSteps = null;
                            Integer columnSteps = null;
                            if (treeMap[rowIdx][findNextInRow].equals("#")) {

                                rowSteps = rowIdx - i;
                                columnSteps = findNextInRow - j;
//                                System.out.println("Found next # at " + rowIdx + ", " + findNextInRow);
//                                System.out.println("--Check for # in steps " + rowSteps + ", " + columnSteps);
                                if (rowSteps != null) {
                                    int nextX = i + columnSteps;
                                    int nextY = j - rowSteps;
//                                    System.out.println("----Next X: " + nextX + ", Next Y: " + nextY);
                                    if (nextX >= 0 && treeMap.length > nextX && nextY >= 0 && nextY < treeMap[nextX].length && treeMap[nextX][nextY].equals("#")) {
//                                        System.out.println("----Found match for # at " + nextX + ", " + nextY);
                                        int lastX = nextX + rowSteps;
                                        int lastY = nextY + columnSteps;
//                                        System.out.println("------Last X: " + lastX + ", Last Y: " + lastY);
                                        if (lastX >= 0 && treeMap.length > lastX && lastY >= 0 && lastY < treeMap[lastX].length && treeMap[lastX][lastY].equals("#")) {
//                                            System.out.println("----------SUCCESS FOUND ONE");
                                            System.out.println("Found square: [%s %s] [%s %s] [%s %s] [%s %s]".formatted(
                                                    i, j,
                                                    rowIdx, findNextInRow,
                                                    nextX, nextY,
                                                    lastX, lastY
                                            ));
                                            result++;
                                        }
                                    }
                                }

                            }
                        }
                    }
                }
            }
        }
        return result + "";
    }
}
