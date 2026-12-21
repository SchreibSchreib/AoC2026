package com.aoc26.days.dayfour.partone;

public class BarcodeRepairer {
    private final char[] _barcode;
    private final char[] _usableCharacters;
    private final String _repairSequence;
    private final int _sequenceLength;

    public BarcodeRepairer(String barcode) {
        _barcode = barcode.toCharArray();
        _usableCharacters = barcode.replace("?", "").toCharArray();
        _repairSequence = getShortestSequence();
        _sequenceLength = _repairSequence.length();
    }

    public int getSequenceLength() {
        return _sequenceLength;
    }

    private String getShortestSequence() {
        if (sequenceNeedsOneInstruction()) {
            return "r";
        }
        return "test";
    }

    private boolean sequenceNeedsOneInstruction() {
        return !(_usableCharacters.length > 1);
    }
}
