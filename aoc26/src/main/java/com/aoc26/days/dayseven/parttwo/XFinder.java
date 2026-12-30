package com.aoc26.days.dayseven.parttwo;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.aoc26.io.refined.Input;
import com.aoc26.io.refined.api.InputManipulator;

public class XFinder {
    private final InputManipulator _inputManipulator;
    private final Map<String, String[]> _mappedInput;
    private final int[] _XCoordinates;

    public XFinder(String inputPath) {
        _inputManipulator = new Input(inputPath);
        _mappedInput = mapInput(_inputManipulator.getList());
        _XCoordinates = calculateCoordinates();
    }

    private int[] calculateCoordinates() {
        return recursiveCalculation(_mappedInput.get("X"));
    }

    private int[] recursiveCalculation(String[] operation) {
        String xCoordinate = operation[0];
        String yCoordinate = operation[2];
        String nextOperation = operation[1];

        if (nextOperation == ".") {
            return new int[] { Integer.valueOf(xCoordinate), Integer.valueOf(yCoordinate) };
        } else if (nextOperation == "-") {
            int[] newFirstCoordinate = recursiveCalculation(_mappedInput.get(xCoordinate));
            int[] newSecondCoordinate = recursiveCalculation(_mappedInput.get(yCoordinate));
            return new int[] { (newFirstCoordinate[0] + newSecondCoordinate[0]) / 2,
                    (newFirstCoordinate[1] + newSecondCoordinate[1]) / 2 };
        } else {
            System.out.println("Gesuchter Schlüssel: " + nextOperation);
            int[] newCoordinate = recursiveCalculation(_mappedInput.get(nextOperation));
            return new int[] { newCoordinate[0] + Integer.valueOf(xCoordinate),
                    newCoordinate[1] + Integer.valueOf(yCoordinate) };
        }
    }

    private Map<String, String[]> mapInput(List<String> inputList) {
        Map<String, String[]> mappedInput = new HashMap<>();

        for (String line : inputList) {
            String[] words = line.split(" ");
            String key = words[0];
            String[] value = buildValue(words);
            mappedInput.put(key, value);
        }
        return mappedInput;
    }

    private String[] buildValue(String[] words) {

        if (Arrays.asList(words).contains("at")) {
            return new String[] { words[3].split(",")[0], ".", words[3].split(",")[1] };
        } else if (Arrays.asList(words).contains("from")) {
            return new String[] { words[2].split(",")[0], words[4], words[2].split(",")[1] };
        } else {
            return new String[] { words[3], "-", words[5] };
        }
    }

    public static void main(String[] args) {
        XFinder shovelFinder = new XFinder("dayseven/input.txt");
        System.out.println(Arrays.toString(shovelFinder._XCoordinates));
    }
}
