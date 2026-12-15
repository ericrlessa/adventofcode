package com.javatorontochallenge.day7;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Graph {

    private Map<String, Set<String>> graph = new HashMap<>();
    private List<Instruction> instructions;
    record LocationVertex(LocationVertex parent, String location){};    


    public Graph(List<Instruction> instructions){
        fillGraphFromInstructions(instructions);
        this.instructions = instructions;
    }

    public Set<String> connections(String loc){
        return this.graph.get(loc);
    }

    private void fillGraphFromInstructions(List<Instruction> instructions){
        for(Instruction inst : instructions){
            if(inst.isFROM()){
                Set<String> connections = graph.getOrDefault(inst.location(), new HashSet<>());
                connections.add(inst.from().sourceLocation());
                graph.put(inst.location(), connections);

                Set<String> connectionsSource = graph.getOrDefault(inst.from().sourceLocation(), new HashSet<>());
                connectionsSource.add(inst.location());
                graph.put(inst.from().sourceLocation(), connectionsSource);
            } 

            if(inst.isBETWEEN()){
                Set<String> connections = graph.getOrDefault(inst.location(), new HashSet<>());
                connections.add(inst.between().fromLocation());
                connections.add(inst.between().toLocation());
                graph.put(inst.location(), connections);

                Set<String> connectionsSourceFrom = graph.getOrDefault(inst.between().fromLocation(), new HashSet<>());
                connectionsSourceFrom.add(inst.location());
                graph.put(inst.between().fromLocation(), connectionsSourceFrom);

                Set<String> connectionsSourceTo = graph.getOrDefault(inst.between().toLocation(), new HashSet<>());
                connectionsSourceTo.add(inst.location());
                graph.put(inst.between().toLocation(), connectionsSourceTo);
            }
        }
    }

    public boolean isConnected(){
        Set<String> allVisited = new HashSet<>();
        count(new LocationVertex(null, "X"), allVisited);
        int total = this.graph.keySet().size();
        System.out.println("Qt vertex found: " + allVisited.size() + " total vertex: " + total);
        return allVisited.size() == total;
    }

    private void count(final LocationVertex locationVertex, final Set<String> visited){

        if(!visited.add(locationVertex.location)){
            return;
        }

        Set<String> connections = graph.get(locationVertex.location);

        for(String loc : connections){
            count(
                new LocationVertex(locationVertex, loc),
                visited
            );
        }
    }

    public List<String> findPathTo(String from, String to){

        LocationVertex v = findPathTo(new LocationVertex(null, from), to, new HashSet<>());

        List<String> result = new ArrayList<>();
        
        while(v.parent != null){
            result.addFirst(v.location);
            v = v.parent;
        }

        result.addFirst(v.location);
        return result;
    }

    private LocationVertex findPathTo(final LocationVertex locationVertex, final String locationToFind, final Set<String> visited){

        if(!visited.add(locationVertex.location)){
            return null;
        }

        if(locationToFind.equals(locationVertex.location)){
            return locationVertex;
        }

        Set<String> connections = graph.get(locationVertex.location);

        for(String loc : connections){
            LocationVertex result = findPathTo(
                new LocationVertex(locationVertex, loc),
                locationToFind,
                visited
            );
            if(result != null){
                return result;
            }
        }

        return null;
    }

}
