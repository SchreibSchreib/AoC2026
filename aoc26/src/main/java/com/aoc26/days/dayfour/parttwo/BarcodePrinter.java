package com.aoc26.days.dayfour.parttwo;

import java.util.List;

import com.aoc26.io.refined.Input;
import com.aoc26.io.refined.api.InputManipulator;

public class BarcodePrinter {
    private final InputManipulator _inputManipulator;
    private final String _barcode;
    private final int _lengthOfSequence;

    public BarcodePrinter(String inputPath) {
        _inputManipulator = new Input(inputPath);
        _barcode = _inputManipulator.getText().replaceAll("\\R", "");
        _lengthOfSequence = getAllSequenceLengths();
    }

    private int getAllSequenceLengths() {
        int sumOfLengths = 0;
            sumOfLengths += new BarcodeRepairer(_barcode).getSequenceLength();
        return sumOfLengths;
    }

    public static void main(String[] args) {
        BarcodePrinter barcodePrinter = new BarcodePrinter("dayfour/input.txt");
        System.out.println(barcodePrinter._lengthOfSequence);
    }
}