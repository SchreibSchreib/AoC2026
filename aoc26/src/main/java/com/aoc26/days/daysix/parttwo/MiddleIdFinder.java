package com.aoc26.days.daysix.parttwo;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import com.aoc26.io.refined.Input;
import com.aoc26.io.refined.api.InputManipulator;

public class MiddleIdFinder {
    private final InputManipulator _inputManipulator;
    private final AdjacencyList _adjacencyList;
    private final int _idOfLightInTheMiddle;

    public MiddleIdFinder(String inputPath) {
        _inputManipulator = new Input(inputPath);
        _adjacencyList = new AdjacencyList(_inputManipulator.getList());
        _idOfLightInTheMiddle = findRequestedId(2026);
    }

    private int findRequestedId(int requestedId) {
        int[][] specificLightsInformation = {
                { 1, 0, 47, 30 },
                { 2, 0, 29, 59 },
                { 3, 0, 56, 35 } };

        executeBroadsearchForSpecificLights(specificLightsInformation, requestedId);

        return 0;
    }

    private void executeBroadsearchForSpecificLights(int[][] specificLightsInformation, int requestedId) {
        Map<Integer, Set<Integer>> adjacencyList = _adjacencyList.getAdjacencyList();

        for (int[] specificLight : specificLightsInformation) {
            Set<Integer> lightsToCheck = Set.of(specificLight[0]);
            Set<Integer> visitedLights = new HashSet<>();
            visitedLights.add(specificLight[0]);
            int distance = 1;

            search: while (!lightsToCheck.isEmpty()) {
                Set<Integer> nextLights = new HashSet<>();

                for (int light : lightsToCheck) {
                    for (int newFoundLight : adjacencyList.get(light)) {
                        if (newFoundLight == requestedId) {
                            specificLight[1] = distance;
                            break search;
                        }
                        if (visitedLights.add(newFoundLight)) {
                            nextLights.add(newFoundLight);
                        }
                    }
                }
                lightsToCheck = nextLights;
                distance++;
            }
        }
    }

    public static void main(String[] args) {
        MiddleIdFinder middleIdFinder = new MiddleIdFinder("daysix/input.txt");
        System.out.println(middleIdFinder._idOfLightInTheMiddle);
    }
}
