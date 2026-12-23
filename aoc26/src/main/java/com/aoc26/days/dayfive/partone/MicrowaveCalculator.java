package com.aoc26.days.dayfive.partone;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class MicrowaveCalculator {
    private final int _numberOfIteration;
    private final Set<Integer> _numbersToCalculateWith;
    private final String[] _arithmeticOperations;
    private final Set<Integer> _newNumbersForNextCalculation;

    public MicrowaveCalculator(int numberOfIteration, Set<Integer> numbersToCalculateWith,
            String[] arithmeticOperations) {
        _numberOfIteration = numberOfIteration;
        _numbersToCalculateWith = numbersToCalculateWith;
        _arithmeticOperations = arithmeticOperations;
        _newNumbersForNextCalculation = new HashSet<>();
        calculateSet();
    }

    public Set<Integer> getNewNumbersForNextCalculation() {
        return _newNumbersForNextCalculation;
    }

    private void calculateSet() {
        for (int number : _numbersToCalculateWith) {
            executeArithmeticOperation(number);
        }
    }

    private void executeArithmeticOperation(int number) {
        for (String operation : _arithmeticOperations) {
            if (operation.startsWith("*")) {
                _newNumbersForNextCalculation.add(number * Integer.parseInt(operation.substring(1)));
            } else if (operation.startsWith("/")) {
                _newNumbersForNextCalculation.add(number / Integer.parseInt(operation.substring(1)));
            } else if (operation.contains("->")) {
                String[] splittedReplaceStatement = operation.split("->");
                _newNumbersForNextCalculation
                        .add(replaceNumbers(number, splittedReplaceStatement[0], splittedReplaceStatement[1]));
            } else if (operation.equals("oct")) {
                _newNumbersForNextCalculation.add(Integer.valueOf(Integer.toOctalString(number)));
            } else if (operation.equals("bksp")) {
                _newNumbersForNextCalculation.add(pressBackspace(number));
            } else {
                int numberToAdd = Integer.valueOf(String.valueOf(number) + operation);
                _newNumbersForNextCalculation.add(numberToAdd);
            }
        }
    }

    private Integer pressBackspace(int number) {
        String numberString = String.valueOf(number);
        if (numberString.length() == 1) {
            return 0;
        } else {
            return Integer.valueOf(numberString.substring(0, numberString.length() - 1));
        }
    }

    private Integer replaceNumbers(int number, String oldNumber, String newNumber) {
        String numberString = String.valueOf(number);
        return Integer.valueOf(numberString.replace(oldNumber, newNumber));
    }
}
