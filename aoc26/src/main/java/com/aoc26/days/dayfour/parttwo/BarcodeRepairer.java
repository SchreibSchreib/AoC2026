package com.aoc26.days.dayfour.parttwo;

public class BarcodeRepairer {
    private final char[] _barcode;
    private final int _minimumSequenceLength;
    private final int _maximumSequenceLength;
    private final int _sequenceLength;

    public BarcodeRepairer(String barcode) {
        _barcode = barcode.toCharArray();
        _minimumSequenceLength = getminimumSequenceLength(barcode);
        _maximumSequenceLength = barcode.length();
        _sequenceLength = getShortestSequence();
    }

    private int getminimumSequenceLength(String barcode) {
        return (int) barcode.replace("?", "")
                .chars()
                .distinct()
                .count();
    }

    public int getSequenceLength() {
        return _sequenceLength;
    }

    private int getShortestSequence() {
        if (sequenceNeedsOneInstruction()) {
            return 1;
        }

        return calculateShortestSequence();

    }

    private int calculateShortestSequence() {
        for (int currentSequenceIndex = _minimumSequenceLength; currentSequenceIndex < _maximumSequenceLength; currentSequenceIndex++) {
            char[] temporaryBarcode = _barcode.clone();
            for (int indexOfChar = 0; indexOfChar < _maximumSequenceLength; indexOfChar++) {
                char currentCharacter = temporaryBarcode[indexOfChar];
                int indexToCheck = indexOfChar % currentSequenceIndex;
                if (currentCharacter != '?') {
                    if ((temporaryBarcode[indexToCheck] == '?' || temporaryBarcode[indexToCheck] == currentCharacter)) {
                        temporaryBarcode[indexToCheck] = currentCharacter;
                    } else {
                        break;
                    }
                }
                if (indexOfChar == _maximumSequenceLength - 1) {
                    return currentSequenceIndex;
                }
            }

        }
        return _maximumSequenceLength;
    }

    private boolean sequenceNeedsOneInstruction() {
        return !(_minimumSequenceLength > 1);
    }
}
