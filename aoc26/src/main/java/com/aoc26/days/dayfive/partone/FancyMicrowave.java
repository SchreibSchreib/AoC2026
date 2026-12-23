package com.aoc26.days.dayfive.partone;

import java.io.Console;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import com.aoc26.io.refined.Input;
import com.aoc26.io.refined.api.InputManipulator;

public class FancyMicrowave {
    private final InputManipulator _inputManipulator;
    private final String[] _arithmeticOperations;
    private final int _sumOfAllPossibleNumbers;

    public FancyMicrowave(String input) {
        _inputManipulator = new Input(input);
        _arithmeticOperations = _inputManipulator.getText()
                .replace("[", "")
                .replace("]", "")
                .split(" ");
        _sumOfAllPossibleNumbers = calculateSum();
    }

    private int calculateSum() {
        int result = 0;
        Set<Integer> setForIteration = new HashSet<>(Set.of(0));

        for (int numberOfIterations = 0; numberOfIterations < 3; numberOfIterations++) {
            MicrowaveCalculator calculatorForCurrentIteration = new MicrowaveCalculator(
                    numberOfIterations,
                    setForIteration,
                    _arithmeticOperations);
            Set<Integer> newNumbers = calculatorForCurrentIteration.getNewNumbersForNextCalculation();
            setForIteration = newNumbers;
            for (int newNumber : newNumbers) {
                result += newNumber;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        FancyMicrowave microwave = new FancyMicrowave("dayfive/testInput.txt");
        System.out.println(microwave._sumOfAllPossibleNumbers);
    }
}
