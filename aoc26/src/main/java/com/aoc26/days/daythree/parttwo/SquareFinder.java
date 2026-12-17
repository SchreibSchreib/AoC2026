package com.aoc26.days.daythree.parttwo;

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
            possibleSquares += countStraightSquares(startingPointY, startingPointX, yPosition);
            if (!isFirst(startingPointX)) {

                for (int xPosition = 0; xPosition < startingPointX; xPosition++) {
                    if (_inputMatrix[yPosition][xPosition] == '#') {
                        possibleSquares += countRotatedSquares(startingPointY, startingPointX, yPosition, xPosition);
                    }
                }
            }

        }
        return possibleSquares;
    }

    private boolean isFirst(int xPosition) {
        return xPosition == 0;
    }

    private int countStraightSquares(int startingPointY, int startingPointX, int yPosition) {
        int xPositionToCheck = startingPointX + (yPosition - startingPointY);
        if (_inputMatrix[yPosition][startingPointX] != '#' || xPositionToCheck > _matrixWidthLimit) {
            return 0;
        }

        if (_inputMatrix[startingPointY][xPositionToCheck] == '#'
                && _inputMatrix[yPosition][xPositionToCheck] == '#') {
            return 1;
        }
        return 0;
    }

    private int countRotatedSquares(int startingPointY, int startingPointX, int yPosition, int xPosition) {
        int yOffset = yPosition - startingPointY;
        int xOffset = startingPointX - xPosition;

        if (yPosition + xOffset > _matrixHeightLimit || startingPointY + xOffset > _matrixHeightLimit
                || xPosition + yOffset > _matrixWidthLimit || startingPointX + yOffset > _matrixWidthLimit) {
            return 0;
        }

        if (_inputMatrix[yPosition + xOffset][xPosition + yOffset] == '#'
                && _inputMatrix[startingPointY + xOffset][startingPointX + yOffset] == '#') {
            return 1;
        }
        return 0;
    }

    public static void main(String[] args) {
        SquareFinder squareFinder = new SquareFinder("daythree/input.txt");
        System.out.println(squareFinder._squareCount);
    }
}