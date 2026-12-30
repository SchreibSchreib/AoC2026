package com.aoc26.days.daysix.parttwo;

import java.util.List;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class AdjacencyList {
    private final List<String> _inputList;
    private final Map<Integer, Set<Integer>> _adjacencyList;
    private final Set<Integer> _specificLightId;
    private final Set<Integer> _cornerLights;

    public AdjacencyList(List<String> inputList) {
        _inputList = inputList;
        _adjacencyList = createAdjacencyList();
        _specificLightId = Set.of(1, 2, 3);
        _cornerLights = findCornerLights();
    }

    private Set<Integer> findCornerLights() {
        Set<Integer> cornerLights = new HashSet<>();

        for (Map.Entry<Integer, Set<Integer>> entry : _adjacencyList.entrySet()) {
            if (entry.getValue().size() == 2) {
                cornerLights.add(entry.getKey());
            }
        }
        return cornerLights;
    }

    private Map<Integer, Set<Integer>> createAdjacencyList() {
        Map<Integer, Set<Integer>> adjacencyList = new HashMap<>();

        for (String line : _inputList) {
            String[] splittedLine = line.split("-");
            int key = Integer.valueOf(splittedLine[0]);
            Set<Integer> connectedLightIds = getConnectedLightIds(splittedLine[1]);

            adjacencyList.computeIfAbsent(key, k -> new HashSet<>()).addAll(connectedLightIds);

            for (int connectedLightId : connectedLightIds) {
                adjacencyList.computeIfAbsent(connectedLightId, k -> new HashSet<>()).add(key);
            }
        }
        return adjacencyList;
    }

    private Set<Integer> getConnectedLightIds(String allLightIds) {
        Set<Integer> connectedLightIds = new HashSet<>();
        String[] ids = allLightIds.split(",");
        for (String id : ids) {
            connectedLightIds.add(Integer.valueOf(id));
        }
        return connectedLightIds;
    }

    public Map<Integer, Set<Integer>> getAdjacencyList() {
        return _adjacencyList;
    }

    public Set<Integer> getCornerLights() {
        return _cornerLights;
    }

    public Set<Integer> getSpecificLights() {
        return _specificLightId;
    }
}
