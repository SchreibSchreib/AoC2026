package com.aoc26.days.daysix.partone;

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

    //ToDo: Eckknoten mitgeben lassen für Breitensuche

    
}
