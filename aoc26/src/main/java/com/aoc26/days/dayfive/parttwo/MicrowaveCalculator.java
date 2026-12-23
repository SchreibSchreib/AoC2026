package com.aoc26.days.dayfive.parttwo;

import java.util.HashSet;
import java.util.Set;

public class MicrowaveCalculator {
    private final Set<Integer> _numbersToCalculateWith;
    private final String[] _arithmeticOperations;
    private final Set<Integer> _newNumbersForNextCalculation;

    public MicrowaveCalculator(Set<Integer> numbersToCalculateWith, String[] arithmeticOperations) {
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
        int newNumber = 0;
        for (String operation : _arithmeticOperations) {
            if (operation.startsWith("*")) {
                newNumber = number * Integer.parseInt(operation.substring(1));
                if (newNumber > 9999) {
                    continue;
                }
                _newNumbersForNextCalculation.add(newNumber);
            } else if (operation.startsWith("/")) {
                _newNumbersForNextCalculation.add(number / Integer.parseInt(operation.substring(1)));
            } else if (operation.contains("->")) {
                String[] splittedReplaceStatement = operation.split("->");
                newNumber = replaceNumbers(number, splittedReplaceStatement[0], splittedReplaceStatement[1]);
                if (newNumber > 9999) {
                    continue;
                }
                _newNumbersForNextCalculation.add(newNumber);
            } else if (operation.equals("oct")) {
                newNumber = Integer.valueOf(Integer.toOctalString(number));
                if (newNumber > 9999) {
                    continue;
                }
                _newNumbersForNextCalculation.add(newNumber);
            } else if (operation.equals("bksp")) {
                _newNumbersForNextCalculation.add(pressBackspace(number));
            } else {
                newNumber = Integer.valueOf(String.valueOf(number) + operation);
                if (newNumber > 9999) {
                    continue;
                }
                _newNumbersForNextCalculation.add(newNumber);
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
