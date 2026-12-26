package com.aoc26.days.daysix.partone;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.aoc26.io.refined.Input;
import com.aoc26.io.refined.api.InputManipulator;

public class MiddleIdFinder {
    private final InputManipulator _inputManipulator;
    private final List<String> _inputList;
    private final Map<Integer, Set<Integer>> _adjancencyList;
    private final int _idOfLightInTheMiddle;

    public MiddleIdFinder(String inputPath) {
        _inputManipulator = new Input(inputPath);
        _inputList = _inputManipulator.getList();
        _adjancencyList = extractAdjacencyList();
    }

    private Map<Integer, Set<Integer>> extractAdjacencyList() {
        Map<Integer, Set<Integer>> adjacencyList = new HashMap<>();

        for (String line : _inputList) {
            String[] splittedLine = line.split("-");
            int key = Integer.valueOf(splittedLine[0]);
            Set<Integer> connectedLightIds = getConnectedLightIds(splittedLine[1]);

            //Adjazenzliste beladen (vorsicht: Einträge für beide Seiten erstellen (links könnten Informationen fehlen))
        }
    }

    private Set<Integer> getConnectedLightIds(String allLightIds) {
        Set<Integer> connectedLightIds = new HashSet<>();
        String[] ids = allLightIds.split(",");
        for (String id : ids) {
            connectedLightIds.add(Integer.valueOf(id));
        }
        return connectedLightIds;
    }
}
