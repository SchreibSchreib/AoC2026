package com.aoc26.days.daythree.partone;

import com.aoc26.io.refined.Input;
import com.aoc26.io.refined.api.InputManipulator;

public class SquareFinder {

    private final InputManipulator _inputManipulator;
    private final char[][] _inputMatrix;
    private final int _matrixHeightLimit;
    private final int _matrixWidthLimit;
    private final int _squareCount;

    public SquareFinder(String inputPath) {
        _inputManipulator = new Input(inputPath);
        _inputMatrix = _inputManipulator.getCharMatrix();
        _matrixHeightLimit = _inputMatrix.length - 1;
        _matrixWidthLimit = _inputMatrix[0].length - 1;
        _squareCount = calculateSquareCount();
    }

    private int calculateSquareCount() {
        int countedSquares = 0;
        for (int y = 0; y <= _matrixHeightLimit; y++) {
            for (int x = 0; x <= _matrixWidthLimit; x++) {
                if (_inputMatrix[y][x] == '#' && !isLast(y, x)) {
                    countedSquares += countValidSquares(y, x);
                }
            }
        }
        return countedSquares;
    }

    private boolean isLast(int y, int x) {
        return y == _matrixHeightLimit || x == _matrixWidthLimit;
    }

    private int countValidSquares(int y, int x) {
        int possibleSquares = 0;
        int startingPointY = y;
        int startingPointX = x;


        for (int yPosition = startingPointY + 1; yPosition <= _matrixHeightLimit; yPosition++) {
            if (_inputMatrix[yPosition][startingPointX] != '#') {
                continue;
            }
            int xPositionToCheck = startingPointX + (yPosition - startingPointY);

            if (xPositionToCheck > _matrixWidthLimit) {
                break;
            }

            if (_inputMatrix[startingPointY][xPositionToCheck] == '#'
                    && _inputMatrix[yPosition][xPositionToCheck] == '#') {
                possibleSquares++;
            }
        }
        return possibleSquares;
    }

    public static void main(String[] args) {
        SquareFinder squareFinder = new SquareFinder("daythree/input.txt");
        System.out.println(squareFinder._squareCount);
    }
}
