package com.aoc26.days.daysix.partone;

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
        _idOfLightInTheMiddle = findMiddleLightId();
    }

    private int findMiddleLightId() {
        int targetDistance = (int) Math.sqrt(_adjacencyList.getAdjacencyList().size() - 1);
        Set<Integer> cornerLights = _adjacencyList.getCornerLights();
        int firstCorner = cornerLights.iterator().next();
        cornerLights.remove(firstCorner);

        Set<Integer> firstBroadsearch = getLightsForTargetDistance(firstCorner, targetDistance);
        int secondCorner = getNeighbourCorner(firstBroadsearch, cornerLights);
        Set<Integer> secondBroadsearch = getLightsForTargetDistance(secondCorner, targetDistance);

        return getMiddleLightId(firstBroadsearch, secondBroadsearch);

    }

    private int getMiddleLightId(Set<Integer> firstFoundLights, Set<Integer> secondFoundLights) {
        for (int light : firstFoundLights) {
            if (secondFoundLights.contains(light)) {
                return light;
            }
        }
        throw new IllegalStateException("No light found.");
    }

    private int getNeighbourCorner(Set<Integer> firstBroadsearch, Set<Integer> cornerLights) {
        for (int cornerLight : cornerLights) {
            if (firstBroadsearch.contains(cornerLight)) {
                return cornerLight;
            }
        }
        throw new IllegalStateException("No neighbour found.");
    }

    private Set<Integer> getLightsForTargetDistance(int corner, int targetDistance) {
        Map<Integer, Set<Integer>> adjacencyList = _adjacencyList.getAdjacencyList();
        Set<Integer> lightsToCheck = Set.of(corner);
        Set<Integer> visitedLights = new HashSet<>();
        visitedLights.add(corner);

        for (int searchedDistance = 0; searchedDistance < targetDistance; searchedDistance++) {
            Set<Integer> nextLights = new HashSet<>();
            for (int light : lightsToCheck) {
                for (int newFoundLight : adjacencyList.get(light)) {
                    if (visitedLights.add(newFoundLight)) {
                        nextLights.add(newFoundLight);
                    }
                }
                visitedLights.add(light);
            }
            lightsToCheck = nextLights;
        }
        return lightsToCheck;
    }

    public static void main(String[] args) {
        MiddleIdFinder middleIdFinder = new MiddleIdFinder("daysix/input.txt");
        System.out.println(middleIdFinder._idOfLightInTheMiddle);
    }
}
