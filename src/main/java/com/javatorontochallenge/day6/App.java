package com.javatorontochallenge.day6;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.graalvm.collections.Pair;

public class App {

    public static void main(String[] args) {
        
        Integer id = App.findIdInMiddleGrid("/day6/input.txt");
        System.out.println("Result: " + id);

    }

    public static Integer findIdInMiddleGrid(String file){

        List<String> inputLines = extractFile(file);

        Map<Integer, List<Integer>> graph = createGraph(inputLines);
        
        List<Integer> corners = findCorners(graph);

        List<Integer> candidatesToMiddleGrid = findCandidatesToMiddleGrid(graph);

        Integer middleGridId = findMiddleGrid(graph, corners, candidatesToMiddleGrid);
        
        return middleGridId;
    }

    private static List<Integer> findCorners(Map<Integer, List<Integer>> graph) {

        List<Integer> result = new ArrayList<>();

        Set<Integer> keys = graph.keySet();
        for(Integer k : keys){
            if(graph.get(k).size() == 2){
                result.add(k);
            }
        }

        if(result.size() != 4){
            throw new RuntimeException("Illegal graph!");
        }

        return result;
    }

    private static Map<Integer, List<Integer>> createGraph(List<String> inputLines) {

        Map<Integer, List<Integer>> result = new HashMap<>();

        for(String line : inputLines){
            String [] vertexConnections = line.split("-");
            Integer v = Integer.valueOf(vertexConnections[0]);
            String [] connections = vertexConnections[1].split(",");
            List<Integer> connectionsList = new ArrayList<>();
            for(String c : connections){
                Integer connection = Integer.valueOf(c.trim());
                connectionsList.add(connection);
                List<Integer> connectionsFromConnection = result.getOrDefault(connection, new ArrayList<>());
                if(!connectionsFromConnection.contains(v)){
                    connectionsFromConnection.add(v);
                    result.put(connection, connectionsFromConnection);
                }
            }
            List<Integer> currentConnections = result.getOrDefault(v, new ArrayList<>());
            currentConnections.addAll(connectionsList);
            result.put(v, currentConnections);
        }

        return result;
    }

    private static List<Integer> findCandidatesToMiddleGrid(Map<Integer, List<Integer>> graph) {
        List<Integer> result = new ArrayList<>();

        Set<Integer> keys = graph.keySet();
        for(Integer k : keys){
            if(graph.get(k).size() == 4){
                result.add(k);
            }
        }

        return result;
    }

    private static Integer findMiddleGrid(Map<Integer, List<Integer>> graph, List<Integer> corners, List<Integer> candidatesToMiddleGrid) {
        
        for(Integer candidate : candidatesToMiddleGrid){
            Integer distance = null;
            for(Integer corner : corners){
                Integer d = findShortestPath(graph, candidate, corner);
                if(distance == null){
                    distance = d;
                }else{
                    if(!d.equals(distance)){
                        distance = null;
                        break;
                    }
                }
            }
            if(distance != null){
                return candidate;
            }
        }

        throw new RuntimeException("Graph error. No vertex in the middle.");
    }

    private static int findShortestPath(Map<Integer, List<Integer>> graph, Integer origin, Integer destiny){

        LinkedList<Pair<Integer, Integer>> verticesToVisit = new LinkedList<>();
        Set<Integer> visited = new HashSet<>();
        
        verticesToVisit.add(Pair.create(origin, 0));

        while(!verticesToVisit.isEmpty()){

            Pair<Integer, Integer> v = verticesToVisit.poll();
            final int nextLevel = v.getRight() + 1;

            for(Integer connection : graph.get(v.getLeft())){
                if(visited.add(connection)){
                    verticesToVisit.add(Pair.create(connection, nextLevel));
                }
            }

            if(v.getLeft().equals(destiny)){
                return v.getRight();
            }
        }

        throw new RuntimeException("Destiny not found!");
    }


    private static List<String> extractFile(String file) throws RuntimeException {
        List<String> result = new ArrayList<>();

        try(InputStream is = App.class.getResourceAsStream(file)){
            
            try(BufferedReader br = new BufferedReader(new InputStreamReader(is))){
                
                String line;
                while((line = br.readLine()) != null){
                    result.add(line.trim());
                }

            }

        } catch (IOException ex) {
            System.getLogger(App.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            throw new RuntimeException(ex);
        }

        return result;
    }

  
}
