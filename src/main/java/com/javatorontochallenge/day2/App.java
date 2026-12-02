package com.javatorontochallenge.day2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Map;

public class App {

    public static void main(String[] args) {

        try (InputStream is = App.class.getResourceAsStream("/day2/input.txt")) {

            BufferedReader br = new BufferedReader(new InputStreamReader(is));

            String line = br.readLine();
            line = line.trim();
            
            System.out.println("distance: " + calculateDistance(line));

            final String rearrangedProgram = rearrangeProgramToFarthertDistance(line);
            final long distanceFarthest = calculateDistance(rearrangedProgram);
            
            System.out.println("rearranged program: " + rearrangedProgram);
            System.out.println("farthest distance: " + distanceFarthest);
        } catch (IOException e) {
            System.err.println("Error reading input file");
            throw new RuntimeException(e);
        }

    }

    public static long calculateDistance(final String program) {
        long total = 0;
        int count = 1;
        final char[] programOrder = new char[] { 'o', 'y', 'g', 'b', 'v', 'r' };
        int programOrderIndex = 0;
        for (char c : program.toCharArray()) {

            while(programOrder[programOrderIndex] != c){
                count++;
                programOrderIndex++;
                programOrderIndex = programOrderIndex == programOrder.length ? 0 : programOrderIndex;
            }
            
            total += count;
            count = 1;
            programOrderIndex++;
            programOrderIndex = programOrderIndex == programOrder.length ? 0 : programOrderIndex;
        }

        return total;
    }

    public static String rearrangeProgramToFarthertDistance(final String program){
        final Map<Character, Integer> programOrder = 
        Map.of(
        'r', 0, 
        'v', 1,
        'b', 2,
        'g', 3,
        'y', 4,
        'o', 5
        );

        Character [] programChars = new Character[program.length()];
        int index = 0;
        for (char c : program.toCharArray()){
            programChars[index++] = c;
        }

        Arrays.sort(programChars, (a, b) -> {
            return programOrder.get(a) - programOrder.get(b);
        });

        StringBuilder result = new StringBuilder();
        for(Character c: programChars){
            result.append(c);
        }

        return result.toString();
    }

    public static long rearrangeAndRecalculate(String program){
        String rearranged = rearrangeProgramToFarthertDistance(program);
        return calculateDistance(rearranged);
    }

}
