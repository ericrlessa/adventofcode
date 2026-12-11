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
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.util.AffineTransformation;
import org.locationtech.jts.geom.util.AffineTransformationBuilder;

public class App {

    public static void main(String[] args) {
        
        // Integer id = App.findIdInMiddleGrid("/day6/input.txt");
        // System.out.println("Result: " + id);

        System.out.println(App.findShortestPath("/day6/input.txt", 1, 2));

       Map<Integer, Pair<Integer, Integer>> coordinates = defineCoordinatesGrid("/day6/input.txt",
            1, Pair.create(47, 30),
            2, Pair.create(29, 59),
            3, Pair.create(56, 35)
        );

        System.out.println("Result: " + coordinates.get(2026));

        coordinates = App.defineCoordinatesGrid("/day6/test1.txt",
                1, Pair.create(11, 20),
                2, Pair.create(10, 22),
                3, Pair.create(12, 20));

        System.out.println("Result: " + coordinates.get(7));

    }

    public static int gridDimension(String file){
        List<String> inputLines = extractFile(file);

        Map<Integer, List<Integer>> graph = createGraph(inputLines);

        int result = gridDimension(graph);

        System.out.println("Total elements: " + graph.keySet().size());
        System.out.println("Grid Dimension: " + result);

        return result;
    }

    public static int gridDimension(Map<Integer, List<Integer>> graph){
        return Double.valueOf(Math.sqrt(graph.keySet().size())).intValue();
    }

    public static Map<Integer, Pair<Integer, Integer>> defineCoordinatesGrid(String file, 
        Integer id1,
        Pair<Integer, Integer> coordinate1,
        Integer id2,
        Pair<Integer, Integer> coordinate2,
        Integer id3,
        Pair<Integer, Integer> coordinate3
    ){
        List<String> inputLines = extractFile(file);

        Map<Integer, List<Integer>> graph = createGraph(inputLines);

        Map<Integer, Pair<Integer, Integer>> coordinates = new HashMap<>();

        Set<Integer> coordinatesSet = new HashSet<>();

        List<Integer> corners = findCorners(graph);

        Integer zeroZeroVertex = corners.getFirst();

        int d = gridDimension(graph);

        List<Integer> axisX = findShortestPath(graph, zeroZeroVertex, corners.get(1));

        if(axisX.size() != d){
            axisX = findShortestPath(graph, zeroZeroVertex, corners.get(2));
        }

        coordinates.put(zeroZeroVertex, Pair.create(0, 0));

        //first line
        for(int j = 0; j < d; j++){
            Integer x = axisX.get(j);
            coordinates.put(x, Pair.create(j, 0));
            coordinatesSet.add(x);
        }

        for(int y = 1; y < d; y++){
            Integer firstNextLine = null, lastNextLine = null;
            for(Integer c : graph.get(axisX.getFirst())){
                if(coordinatesSet.add(c)){
                    firstNextLine = c;
                    break;
                }
            }
            for(Integer c : graph.get(axisX.getLast())){
                if(coordinatesSet.add(c)){
                    lastNextLine = c;
                    break;
                }
            } 

            axisX = findShortestPath(graph, firstNextLine, lastNextLine);
            for(int x = 0; x < d; x++){
                Integer vertex = axisX.get(x);
                coordinates.put(vertex, Pair.create(x, y));
                coordinatesSet.add(vertex);
            }
        }


        AffineTransformation transf = getAffineTransformation(coordinates.get(id1), coordinates.get(id2), coordinates.get(id3), coordinate1, coordinate2, coordinate3);

        for(Integer k :  coordinates.keySet()){
            Pair<Integer, Integer> p = coordinates.get(k);
            
            Coordinate newPoint = new Coordinate(p.getLeft(), p.getRight());
            Coordinate result = transf.transform(newPoint, new Coordinate());

            coordinates.put(k, Pair.create(Double.valueOf(result.getX()).intValue(), Double.valueOf(result.getY()).intValue()));
        }

        return coordinates;

    }

    public static AffineTransformation getAffineTransformation(Pair<Integer, Integer> src1, 
        Pair<Integer, Integer> src2, Pair<Integer, Integer> src3, Pair<Integer, Integer> dst1,
        Pair<Integer, Integer> dst2, Pair<Integer, Integer> dst3){
            
        AffineTransformationBuilder builder = new AffineTransformationBuilder(
            new Coordinate(src1.getLeft(), src1.getRight()), new Coordinate(src2.getLeft(), src2.getRight()), new Coordinate(src3.getLeft(), src3.getRight()),
            new Coordinate(dst1.getLeft(), dst1.getRight()), new Coordinate(dst2.getLeft(), dst2.getRight()), new Coordinate(dst3.getLeft(), dst3.getRight())
        );

        AffineTransformation transform = builder.getTransformation();
        return transform;
    }

    public static int findShortestPath(String file, int origin, int destiny){
        List<String> inputLines = extractFile(file);

        Map<Integer, List<Integer>> graph = createGraph(inputLines);

        return findShortestPath(graph, 1, 2).size();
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
                Integer d = findShortestPath(graph, candidate, corner).size();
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

    record VertexVisited(VertexVisited parent, Integer vertex, Integer level){};    

    private static List<Integer> findShortestPath(Map<Integer, List<Integer>> graph, Integer origin, Integer destiny){

        LinkedList<VertexVisited> verticesToVisit = new LinkedList<>();
        Set<Integer> visited = new HashSet<>();
        
        verticesToVisit.add(new VertexVisited(null, origin, 0));

        while(!verticesToVisit.isEmpty()){

            VertexVisited v = verticesToVisit.poll();
            final int nextLevel = v.level + 1;

            for(Integer connection : graph.get(v.vertex)){
                if(visited.add(connection)){
                    verticesToVisit.add(new VertexVisited(v, connection, nextLevel));
                }
            }

            if(v.vertex.equals(destiny)){
                return extractPath(v);
            }
        }

        throw new RuntimeException("Destiny not found!");
    }

    private static List<Integer> extractPath(VertexVisited v){
        List<Integer> result = new ArrayList<>();

        while(v.parent != null){
            result.addFirst(v.vertex);
            v = v.parent;
        }

        result.addFirst(v.vertex);

        return result;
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
