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
        int sideLength = (int) Math.sqrt(_adjacencyList.getAdjacencyList().size()) - 1;
        Set<Integer> cornerLights = _adjacencyList.getCornerLights();
        int firstCorner = cornerLights.iterator().next();
        Set<Integer> firstBroadsearch = getLightsForTargetDistance(firstCorner, sideLength);
        int secondCorner = getNeighbourCorner(firstBroadsearch, cornerLights);

        int[][] specificLightsInformation = {
                { 1, 0, 0, 47, 30 },
                { 2, 0, 0, 29, 59 },
                { 3, 0, 0, 56, 35 },
                { requestedId, 0, 0, 0, 0 } };
        calculateDistanceFromCorners(specificLightsInformation, firstCorner, secondCorner);

        int[][] localCoordinates = calculateLocalCoordinates(specificLightsInformation, sideLength);

        int[] coordinatesOfRequestedLight = transformCoordinates(specificLightsInformation, localCoordinates);

        return coordinatesOfRequestedLight;
    }

    private int[] transformCoordinates(int[][] specificLightsInformation, int[][] localCoordinates) {

        for (int orientation = 0; orientation < 8; orientation++) {
            int[] referencePoint = transformPoint(localCoordinates[0][1], localCoordinates[0][2], orientation);
            int translationX = specificLightsInformation[0][3] - referencePoint[0];
            int translationY = specificLightsInformation[0][4] - referencePoint[1];
            boolean validOrientation = true;

            for (int i = 1; i < 3; i++) {
                int[] transformedPoint = transformPoint(localCoordinates[i][1], localCoordinates[i][2], orientation);

                transformedPoint[0] += translationX;
                transformedPoint[1] += translationY;

                if (transformedPoint[0] != specificLightsInformation[i][3]
                        || transformedPoint[1] != specificLightsInformation[i][4]) {
                    validOrientation = false;
                    break;
                }
            }

            if (validOrientation) {

                int[] requestedPoint = transformPoint(
                        localCoordinates[3][1], localCoordinates[3][2], orientation);

                requestedPoint[0] += translationX;
                requestedPoint[1] += translationY;

                return requestedPoint;
            }
        }
        throw new IllegalStateException("No valid orientation found");
    }

    private int[] transformPoint(int x, int y, int orientation) {
        return switch (orientation) {
            case 0 -> new int[] { x, y };
            case 1 -> new int[] { -y, x };
            case 2 -> new int[] { -x, -y };
            case 3 -> new int[] { y, -x };
            case 4 -> new int[] { -x, y };
            case 5 -> new int[] { x, -y };
            case 6 -> new int[] { y, x };
            case 7 -> new int[] { -y, -x };
            default -> throw new IllegalArgumentException("Invalid orientation");
        };
    }

    private int[][] calculateLocalCoordinates(int[][] specificLightsInformation, int sideLength) {
        int[][] localCoordinates = new int[specificLightsInformation.length][3];

        for (int yIndex = 0; yIndex < specificLightsInformation.length; yIndex++) {
            int localYPosition = (specificLightsInformation[yIndex][1] + specificLightsInformation[yIndex][2]
                    - sideLength) / 2;
            int localXPosition = specificLightsInformation[yIndex][1] - localYPosition;
            localCoordinates[yIndex][0] = specificLightsInformation[yIndex][0];
            localCoordinates[yIndex][1] = localXPosition;
            localCoordinates[yIndex][2] = localYPosition;
        }
        return localCoordinates;
    }

    private void calculateDistanceFromCorners(
            int[][] specificLightsInformation,
            int firstCorner,
            int secondCorner) {

        calculateDistanceFromCorner(specificLightsInformation, firstCorner, 1);
        calculateDistanceFromCorner(specificLightsInformation, secondCorner, 2);
    }

    private void calculateDistanceFromCorner(int[][] specificLightsInformation, int corner, int i) {
        Map<Integer, Set<Integer>> adjacencyList = _adjacencyList.getAdjacencyList();

        Set<Integer> lightsToCheck = Set.of(corner);
        Set<Integer> visitedLights = new HashSet<>();
        visitedLights.add(corner);

        int distance = 0;
        int foundLights = 0;

        while (!lightsToCheck.isEmpty()) {
            Set<Integer> nextLights = new HashSet<>();

            for (int light : lightsToCheck) {
                for (int[] specificLight : specificLightsInformation) {
                    if (light == specificLight[0]) {
                        specificLight[i] = distance;
                        foundLights++;
                    }
                }
                if (foundLights == specificLightsInformation.length) {
                    return;
                }
                for (int newFoundLight : adjacencyList.get(light)) {
                    if (visitedLights.add(newFoundLight)) {
                        nextLights.add(newFoundLight);
                    }
                }
            }
            lightsToCheck = nextLights;
            distance++;
        }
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

    private int getNeighbourCorner(Set<Integer> firstBroadsearch, Set<Integer> cornerLights) {
        for (int cornerLight : cornerLights) {
            if (firstBroadsearch.contains(cornerLight)) {
                return cornerLight;
            }
        }
        throw new IllegalStateException("No neighbour found.");
    }

    public static void main(String[] args) {
        SpecificLightFinder middleIdFinder = new SpecificLightFinder("daysix/input.txt");
        System.out.println(Arrays.toString(middleIdFinder._idOfRequestedLight));
    }
}