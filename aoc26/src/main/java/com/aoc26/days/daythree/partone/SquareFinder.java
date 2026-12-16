package com.aoc26.days.daythree.partone;

import com.aoc26.io.refined.Input;
import com.aoc26.io.refined.api.InputManipulator;

public class SquareFinder {

    private final InputManipulator _inputManipulator;
    private final char[][] _inputMatrix;
    private final int _squareCount;

    public SquareFinder(String inputPath) {
        _inputManipulator = new Input(inputPath);
        _inputMatrix = _inputManipulator.getCharMatrix();
        _squareCount = calculateSquareCount();
}

    private int calculateSquareCount() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'calculateSquareCount'");
    }
