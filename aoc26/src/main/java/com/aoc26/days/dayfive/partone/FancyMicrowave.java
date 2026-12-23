package com.aoc26.days.dayfive.partone;

import java.util.HashSet;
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
        Set<Integer> setForIteration = new HashSet<>(Set.of(0));
        Set<Integer> setForSummation = new HashSet<>();

        for (int numberOfIterations = 0; numberOfIterations < 3; numberOfIterations++) {
            MicrowaveCalculator calculatorForCurrentIteration = new MicrowaveCalculator(
                    setForIteration,
                    _arithmeticOperations);
            Set<Integer> newNumbers = calculatorForCurrentIteration.getNewNumbersForNextCalculation();
            setForIteration = newNumbers;
            for (int newNumber : newNumbers) {
                setForSummation.add(newNumber);
            }
        }
        return setForSummation.stream().mapToInt(Integer::intValue).sum();
    }

    public static void main(String[] args) {
        FancyMicrowave microwave = new FancyMicrowave("dayfive/input.txt");
        System.out.println(microwave._sumOfAllPossibleNumbers);
    }
}
