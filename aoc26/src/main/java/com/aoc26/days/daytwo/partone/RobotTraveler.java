package com.aoc26.days.daytwo.partone;

import com.aoc26.io.refined.Input;
import com.aoc26.io.refined.api.InputManipulator;

public class RobotTraveler {

    private final InputManipulator _inputManipulator;
    private final char[] _inputArray;
    private final char[] _colorPattern;
    private final int _traveledDistance;

    public RobotTraveler(String inputPath) {
        _inputManipulator = new Input(inputPath);
        _inputArray = _inputManipulator.getCharArray();
        _colorPattern = "obbvb".toCharArray();
        _traveledDistance = calculateTraveledDistance();
    }

    private int calculateTraveledDistance() {
        int traveledDistance = 0;

        //ToDO: Declare iterate Condition to exit while loop properly
        while (traveledDistance < _inputArray.length) {
            for (char color : _colorPattern) {
                traveledDistance += getNextWaypoint(color, traveledDistance);
            }
        }
        return traveledDistance;
    }

    private int getNextWaypoint(char color, int traveledDistance) {
        int nextWaypoint = 0;

        for (int i = traveledDistance + 1; i < _inputArray.length; i++) {
            if (_inputArray[i] == color) {
                nextWaypoint = i - traveledDistance;
                break;
            }
        }
        return nextWaypoint;
    }

    public static void main(String[] args) {
        String inputPath = "daytwo/testInput.txt";
        RobotTraveler traveler = new RobotTraveler(inputPath);
        System.out.println("Traveled Distance: " + traveler._traveledDistance);
    }
}
