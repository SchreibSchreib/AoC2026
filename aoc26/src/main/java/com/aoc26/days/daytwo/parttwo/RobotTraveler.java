package com.aoc26.days.daytwo.parttwo;

import java.util.HashMap;
import java.util.Map;

import com.aoc26.io.refined.Input;
import com.aoc26.io.refined.api.InputManipulator;

public class RobotTraveler {

    private final InputManipulator _inputManipulator;
    private final char[] _inputArray;
    private final char[] _rearrangedColorPattern;
    private final Map<Character, Integer> _colorOccurrences;
    private final int _traveledDistance;

    public RobotTraveler(String inputPath) {
        _inputManipulator = new Input(inputPath);
        _inputArray = _inputManipulator.getCharArray();
        _rearrangedColorPattern = "rvbgyo".toCharArray();
        _colorOccurrences = loadMap();
        _traveledDistance = calculateTraveledDistance();
    }

    private int calculateTraveledDistance() {
        int traveledDistance = 0;
        int distanceTracker = 0;

        for (char color : _rearrangedColorPattern) {
            int occurrences = _colorOccurrences.getOrDefault(color, 0);

            if (occurrences > 0) {
                traveledDistance += 6 * occurrences - distanceTracker;
                distanceTracker = 0;
            }
            distanceTracker++;
        }
        return traveledDistance;
    }

    private Map<Character, Integer> loadMap() {
        Map<Character, Integer> colorOccurrences = initializeColorMap();
        for (char color : _inputArray) {
            if (colorOccurrences.containsKey(color)) {
                colorOccurrences.put(color, colorOccurrences.get(color) + 1);
            }
        }
        return colorOccurrences;
    }

    private Map<Character, Integer> initializeColorMap() {
        Map<Character, Integer> colorOccurrences = new HashMap<>();
        for (char color : _rearrangedColorPattern) {
            colorOccurrences.put(color, 0);
        }
        return colorOccurrences;
    }

    public static void main(String[] args) {
        String inputPath = "daytwo/testInput.txt";
        RobotTraveler traveler = new RobotTraveler(inputPath);
        System.out.println("Traveled Distance: " + traveler._traveledDistance);
    }
}
