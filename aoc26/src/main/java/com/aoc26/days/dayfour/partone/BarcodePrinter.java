package com.aoc26.days.dayfour.partone;

import java.util.List;

import com.aoc26.io.refined.Input;
import com.aoc26.io.refined.api.InputManipulator;

public class BarcodePrinter {
    private final InputManipulator _inputManipulator;
    private final List<String> _barcodeList;
    private final int _lengthOfAllSequences;

    public BarcodePrinter(String inputPath) {
        _inputManipulator = new Input(inputPath);
        _barcodeList = _inputManipulator.getLines();
        _lengthOfAllSequences = getAllSequenceLengths();
    }

    private int getAllSequenceLengths() {
        int sumOfLengths = 0;
        for (String barcode : _barcodeList) {
            sumOfLengths += new BarcodeRepairer(barcode).getSequenceLength();
        }
        return sumOfLengths;
    }

    public static void main(String[] args) {
        BarcodePrinter barcodePrinter = new BarcodePrinter("dayfour/input.txt");
        System.out.println(barcodePrinter._lengthOfAllSequences);
    }
}
