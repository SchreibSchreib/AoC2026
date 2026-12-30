package com.aoc26.days.daysix.parttwo;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import com.aoc26.io.refined.Input;
import com.aoc26.io.refined.api.InputManipulator;

public class SpecificLightFinder {
    private final InputManipulator _inputManipulator;
    private final AdjacencyList _adjacencyList;
    private final int[] _idOfRequestedLight;

    public SpecificLightFinder(String inputPath) {
        _inputManipulator = new Input(inputPath);
        _adjacencyList = new AdjacencyList(_inputManipulator.getList());
        _idOfRequestedLight = findRequestedId(2026);
    }

    private int[] findRequestedId(int requestedId) {
        int[][] specificLightsInformation = {
                { 1, 0, 47, 30 },
                { 2, 0, 29, 59 },
                { 3, 0, 56, 35 } };

        executeBroadsearchForSpecificLights(specificLightsInformation, requestedId);
        int[] coordinatesOfRequestedLight = calculateCoordinates(specificLightsInformation);

        return coordinatesOfRequestedLight;
    }

    private int[] calculateCoordinates(int[][] specificLightsInformation) {
        int[][] transformedLightInformation = calculateCoordinateTransformation(specificLightsInformation);
        int[][] squareBounds = calculateSquareBounds(transformedLightInformation);
        int[] intersectionBounds = calculateIntersectionBounds(squareBounds);

        return new int[0];
    }

    private int[] calculateIntersectionBounds(int[][] squareBounds) {
        int[] intersectionBounds = new int[squareBounds[0].length];

        for (int i = 0; i < intersectionBounds.length; i++) {
            int bound = squareBounds[0][i];

            for (int y = 1; y < squareBounds.length; y++) {
                if (i % 2 == 0) {
                    bound = Math.max(bound, squareBounds[y][i]);
                } else {
                    bound = Math.min(bound, squareBounds[y][i]);
                }
            }
            intersectionBounds[i] = bound;
        }
        System.out.println(Arrays.toString(intersectionBounds));
        return intersectionBounds;
    }

    private int[][] calculateSquareBounds(int[][] transformedLightInformation) {
        int[][] squareBounds = new int[transformedLightInformation.length][4];

        for (int yIndex = 0; yIndex < transformedLightInformation.length; yIndex++) {
            int yMin = transformedLightInformation[yIndex][2] - transformedLightInformation[yIndex][1];
            int yMax = transformedLightInformation[yIndex][2] + transformedLightInformation[yIndex][1];
            int xMin = transformedLightInformation[yIndex][3] - transformedLightInformation[yIndex][1];
            int xMax = transformedLightInformation[yIndex][3] + transformedLightInformation[yIndex][1];

            squareBounds[yIndex][0] = yMin;
            squareBounds[yIndex][1] = yMax;
            squareBounds[yIndex][2] = xMin;
            squareBounds[yIndex][3] = xMax;
        }
        return squareBounds;
    }

    private int[][] calculateCoordinateTransformation(int[][] specificLightsInformation) {
        int[][] transformedLightInformation = new int[specificLightsInformation.length][4];

        for (int yIndex = 0; yIndex < specificLightsInformation.length; yIndex++) {
            transformedLightInformation[yIndex][0] = specificLightsInformation[yIndex][0];
            transformedLightInformation[yIndex][1] = specificLightsInformation[yIndex][1];
            transformedLightInformation[yIndex][2] = specificLightsInformation[yIndex][3]
                    + specificLightsInformation[yIndex][2];
            transformedLightInformation[yIndex][3] = specificLightsInformation[yIndex][3]
                    - specificLightsInformation[yIndex][2];
        }
        return transformedLightInformation;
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
        SpecificLightFinder middleIdFinder = new SpecificLightFinder("daysix/input.txt");
        System.out.println(middleIdFinder._idOfRequestedLight);
    }
}