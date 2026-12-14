package com.aoc26.days.dayone.partone;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.aoc26.io.refined.Input;
import com.aoc26.io.refined.api.InputManipulator;

public class IDIdentifier {

    private final InputManipulator _inputManipulator;
    private final List<String> _inputList;
    private final Map<String, Integer> _idMap;
    private List<Map.Entry<String, Integer>> _threeHighestIntegers;
    private int _result;

    public IDIdentifier(String inputPath) {
        _inputManipulator = new Input(inputPath);
        _inputList = _inputManipulator.getLines();
        _idMap = loadMap();
        _threeHighestIntegers = getThreeHighestIntegers();
        _result = calculateResult();
    }

    private Map<String, Integer> loadMap() {
        Map<String, Integer> idMap = new HashMap<>();
        for (String line : _inputList) {
            idMap.merge(line, 1, Integer::sum);
        }
        return idMap;
    }

    private List<Map.Entry<String, Integer>> getThreeHighestIntegers() {
        return _idMap.entrySet()
                .stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
                .limit(3)
                .toList();
    }

    private int calculateResult() {
        int result = 1;
        for (Map.Entry<String, Integer> entry : _threeHighestIntegers) {
            result *= Integer.parseInt(entry.getKey());
        }
        return result;
    }

    public static void main(String[] args) {
        String inputPath = "dayone/input.txt";
        IDIdentifier identifier = new IDIdentifier(inputPath);
        System.out.println("Result: " + identifier._result);
    }
}
