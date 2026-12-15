package com.aoc26.io.refined;

import java.util.Deque;
import java.util.List;

import com.aoc26.io.raw.RessourceInput;
import com.aoc26.io.raw.api.InputSource;
import com.aoc26.io.refined.api.InputManipulator;

public class Input implements InputManipulator {

    private final InputSource _inputSource;
    private final String _inputText;
    private final List<String> _inputLines;

    public Input(String inputSource) {
        _inputSource = new RessourceInput(inputSource);
        _inputText = _inputSource.readInput();
        _inputLines = _inputText.lines().toList();
    }

    @Override
    public String getText() {
        return _inputText;
    }

    @Override
    public List<String> getLines() {
        return _inputLines;
    }

    @Override
    public List<String> splitBySeparator(String separator) {
        return List.of(_inputText.split(separator));
    }

    @Override
    public Deque<String> getLinesAsDeque() {
        return new java.util.ArrayDeque<>(_inputLines);
    }

    @Override
    public char[][] getCharMatrix() {
        int rows = _inputLines.size();
        int cols = _inputLines.get(0).length();
        char[][] matrix = new char[rows][cols];

        for (int i = 0; i < rows; i++) {
            matrix[i] = _inputLines.get(i).toCharArray();
        }

        return matrix;
    }

    @Override
    public char[] getCharArray() {
        return _inputText.toCharArray();
    }

}
