package com.aoc26.days.daytwo.partone;

import com.aoc26.io.refined.Input;
import com.aoc26.io.refined.api.InputManipulator;

public class RobotTraveler {

    private final InputManipulator _inputManipulator;
    private final char[] _inputArray;
    private final String _colorPattern;
    private final int _traveledDistance;

    public RobotTraveler(String inputPath) {
        _inputManipulator = new Input(inputPath);
        _inputArray = _inputManipulator.getCharArray();
        _colorPattern = "roygbv";
        _traveledDistance = calculateTraveledDistance();
    }

    private int calculateTraveledDistance() {
        int traveledDistance = 0;
        int currentPosition = 0;

        for (char waypoint : _inputArray) {
            int nextPosition = findNextPosition(waypoint, currentPosition);
            int distanceToNextWaypoint = calculateDistance(currentPosition, nextPosition);
            traveledDistance += distanceToNextWaypoint;
            currentPosition = nextPosition;
        }

        return traveledDistance;
    }

    private int calculateDistance(int currentPosition, int nextPosition) {
        if (currentPosition == nextPosition) {
            return 6;
        } else if (currentPosition < nextPosition) {
            return nextPosition - currentPosition;
        }
        return 6 -(currentPosition - nextPosition);
    }

    private int findNextPosition(char waypoint, int currentPosition) {
        return _colorPattern.indexOf(waypoint);
    }

    public static void main(String[] args) {
        String inputPath = "daytwo/input.txt";
        RobotTraveler traveler = new RobotTraveler(inputPath);
        System.out.println("Traveled Distance: " + traveler._traveledDistance);
    }
}