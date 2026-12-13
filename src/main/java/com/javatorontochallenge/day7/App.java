package com.javatorontochallenge.day7;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class App {

    public static void main(String[] args) {
        
        // Instruction.Coordinate c = findShovelCoordinate("/day7/input.txt"); 
        // System.out.println(c);
        // findGiantXCoordinate("/day7/input.txt");

    }

    public static Instruction.Coordinate findCoordinatesByLocation(String file, String location){
        List<String> instructionsDescList = readFile(file);

        List<Instruction> instructions = instructionsDescList.stream().map(Instruction::create).collect(Collectors.toList());

        List<Instruction> atList = instructions.stream().filter(i -> i.op() instanceof Instruction.AT).collect(Collectors.toList());

        List<Instruction> fromList = instructions.stream().filter(i -> i.op() instanceof Instruction.FROM).collect(Collectors.toList());

        List<Instruction> betweenList = instructions.stream().filter(i -> i.op() instanceof Instruction.BETWEEN).collect(Collectors.toList());

        Map<String, Instruction.Coordinate> coordinatesByLocation = new HashMap<>();

        atList.stream().forEach(i -> coordinatesByLocation.put(i.location(), i.at()));

        while(coordinatesByLocation.get(location) == null){
            processFrom(fromList, coordinatesByLocation);
            processBetween(betweenList, coordinatesByLocation);
        }

        return coordinatesByLocation.get(location);
    }

    public static Instruction.Coordinate findShovelCoordinate(String file){
        return findCoordinatesByLocation(file, Instruction.SHOVEL);
    }

    public static Instruction.Coordinate findGiantXCoordinate(String file){
        return findCoordinatesByLocation(file, "X");
    }

    private static void processFrom(List<Instruction> fromList,
            Map<String, Instruction.Coordinate> coordinatesByLocation) {
        fromList.stream().forEach(i -> {

            Instruction.Coordinate sourceCoordinate = coordinatesByLocation.get(i.from().sourceLocation());
            if(sourceCoordinate != null){
                coordinatesByLocation.put(i.location(), i.from(sourceCoordinate));
            }else{
                Instruction.Coordinate locationCoordinate = coordinatesByLocation.get(i.location());
                if(locationCoordinate != null){
                    coordinatesByLocation.put(i.from().sourceLocation(), i.fromInverted(locationCoordinate));
                }
            }
        });
    }

    private static void processBetween(List<Instruction> betweenList,
            Map<String, Instruction.Coordinate> coordinatesByLocation) {
        betweenList.stream().forEach(i -> {


            Instruction.Coordinate from = coordinatesByLocation.get(i.between().fromLocation());
            Instruction.Coordinate to = coordinatesByLocation.get(i.between().toLocation());
            if(from != null && to != null){
                coordinatesByLocation.put(i.location(), i.between(from, to));
            }else{
                Instruction.Coordinate leftSide = coordinatesByLocation.get(i.location());
                if(leftSide != null){
                    if(from != null){
                        coordinatesByLocation.put(i.between().toLocation(), i.betweenInverted(leftSide, from));
                    }else if(to != null){
                        coordinatesByLocation.put(i.between().fromLocation(), i.betweenInverted(leftSide, to));
                    }
                }else{
                    List<Instruction> otherBetween = betweenList.stream().filter(other ->
                            ( other.between().fromLocation().equals(i.between().fromLocation())
                            && other.between().toLocation().equals(i.between().toLocation()) 
                            ||
                            other.between().fromLocation().equals(i.between().toLocation())
                            && other.between().toLocation().equals(i.between().fromLocation()) 
                            )
                            && !other.location().equals(i.location())
                            && coordinatesByLocation.get(other.location()) != null
                    ).collect(Collectors.toList());
                    if(!otherBetween.isEmpty()){
                        coordinatesByLocation.put(i.location(), coordinatesByLocation.get(otherBetween.getFirst().location()));
                    }
                }
            }
        });
    }

    public static List<String> readFile(String file){
        try(InputStream is = App.class.getResourceAsStream(file)){
            try(BufferedReader br = new BufferedReader(new InputStreamReader(is))){
                return br.lines().collect(Collectors.toList());
            }
        }catch(IOException e){
            throw new RuntimeException("Error reading file!");
        }
    }

}
