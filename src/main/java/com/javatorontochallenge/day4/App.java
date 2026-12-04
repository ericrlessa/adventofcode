package com.javatorontochallenge.day4;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

public class App {

    public static void main(String[] args) {
        System.out.println("Result: " + calculateMinimumInstructionsToPrintBarcodeFromFile("/day4/input.txt") );
    }

    public static int calculateMinimumInstructionsToPrintBarcodeFromFile(String file) {
        try (InputStream is = App.class.getResourceAsStream(file)) {

            BufferedReader br = new BufferedReader(new InputStreamReader(is));

            int result = 0;
            String line;
            while((line = br.readLine()) != null){
                line = line.trim();
                if(line.isEmpty()){
                    continue;
                }

                result += calculateMinimumInstructionsToPrintBarcode(line);
            }

            return result;

        } catch (IOException e) {
            System.err.println("Error reading input file");
            throw new RuntimeException(e);
        }
    }

    public static int calculateMinimumInstructionsToPrintBarcode(String barcode) {
        return calculateMinimumInstructionsToPrintBarcode(barcode, "");
    }

    /**
     * Each line of text in the list represents a single barcode. 
     * Barcodes consist of an ordered list of any of six colors: 
     *          red (r)
     *          orange (o)
     *          yellow (y)
     *          green (g)
     *          blue (b)
     *          violet (v)
     * 
     * @param barcode
     * @return
     */
    public static int calculateMinimumInstructionsToPrintBarcode(final String barcode, String sequence) {
        
        if(repeated(sequence, barcode)){
            return sequence.length();
        }

        if(sequence.length() == barcode.length()){
            return -1;
        }

        char [] colors = new char[]{'r', 'o', 'y', 'g', 'b', 'v'};

        for(int i = sequence.length(); i < barcode.length(); i++){
            char c = barcode.charAt(i);
            if(c == '?'){
                int min = Integer.MAX_VALUE;
                for(char color : colors){
                    String sequenceReplacedMark = sequence + color;
                    if(repeated(sequenceReplacedMark, barcode)){
                        return sequenceReplacedMark.length();
                    }else{
                       String barcodeReplacedMark = barcode.substring(0, i) + color + barcode.substring(i+1, barcode.length());
                       final int minimumInstructions = calculateMinimumInstructionsToPrintBarcode(barcodeReplacedMark, sequenceReplacedMark);
                       if(minimumInstructions > 0){
                            min = Integer.min(min, minimumInstructions);
                       }
                    }
                }
                if(min != Integer.MAX_VALUE){
                    return min;
                }
            }else{
                sequence += c;
                if(repeated(sequence, barcode)){
                    return sequence.length();
                }
            }
        }
        
        return -1;
    }

    public static boolean repeated(String sequence, String barcode){
        
        if(sequence.isEmpty()){
            return false;
        }

        int index = 0;
        for (char c : barcode.toCharArray()){
            if(c != '?' && c != sequence.charAt(index)){
                return false;
            }

            index++;
            if(index == sequence.length()){
                index = 0;
            }
        }

        return true;
    }

}
