package com.javatorontochallenge.day9;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class App {

    public static void main (String [] args){
    }

    public static long calculateTimeToPrint(String file){
        char[][] grid = readFile(file);

        Mainboard board = new Mainboard(grid);
        return board.calculateTimeToPrintFirstPart();
    }

    public static long calculateTimeToPrintFull(String file){
        char[][] grid = readFile(file);

        Mainboard board = new Mainboard(grid);
        return board.calculateTimeToPrintFull();
    }

    static char[][] readFile(String file){

        List<String> grid = new ArrayList<>();
        try(InputStream is = App.class.getResourceAsStream(file)){
            try(BufferedReader br = new BufferedReader(new InputStreamReader(is))){
                
                String line;
                while((line = br.readLine()) != null){
                    if(!line.trim().isBlank() && !line.trim().isEmpty()){
                        grid.add(line.trim());
                    }
                }
            }
        }catch(IOException e){
            throw new RuntimeException("Error reading the file: %s".formatted(file));
        }

        char result[][] = new char[grid.size()][grid.get(0).length()];

        for(int i = 0; i < grid.size(); i++){
            result[i] = grid.get(i).toCharArray();
        }

        return result;
    }

}
