package com.aoc26.days.dayfour.partone;

public class BarcodeRepairer {
    private final char[] _barcode;
    private final String _repairSequence;
    private final int _sequenceLength;

    public BarcodeRepairer(String barcode) {
        _barcode = barcode.toCharArray();
        _repairSequence = getShortestSequence();
        _sequenceLength = _repairSequence.length();
    }

    public int getSequenceLength() {
        return _sequenceLength;
    }

    private String getShortestSequence() {
        if (sequenceNeedsOneInstruction()){
            return "r";
        }
        return "r";
    }

    private boolean sequenceNeedsOneInstruction() {
        int numberOfCharacters = 0;
        for (char character : _barcode){
            if (character != '?'){
                numberOfCharacters++;
                if (numberOfCharacters > 1){
                    return false;
                }
            }
        }

        //ToDo: Logik finden
        return true;
    }
}
