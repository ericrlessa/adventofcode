package com.javatorontochallenge.day4;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

public class App {

    public static void main(String[] args) {
        System.out.println("Result: " + calculateMinimumInstructionsToPrintBarcodeFromFile("/day4/input.txt"));
        System.out.println("Result: " + calculateMinimumInstructionsToPrintBarcodeFromFileJoiningLines("/day4/input.txt"));
    }

    public static int calculateMinimumInstructionsToPrintBarcodeFromFileJoiningLines(String file) {
        try (InputStream is = App.class.getResourceAsStream(file)) {

            BufferedReader br = new BufferedReader(new InputStreamReader(is));

            String barcode = "";
            String line;
            while ((line = br.readLine()) != null) {
                barcode += line.trim();
            }
            
            return calculateMinimumInstructionsToPrintBarcode(barcode);

        } catch (IOException e) {
            System.err.println("Error reading input file");
            throw new RuntimeException(e);
        }
    }

    public static int calculateMinimumInstructionsToPrintBarcodeFromFile(String file) {
        try (InputStream is = App.class.getResourceAsStream(file)) {

            BufferedReader br = new BufferedReader(new InputStreamReader(is));

            int result = 0;
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) {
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
        return calculateMinimumInstructionsToPrintBarcode(barcode, barcode.substring(0, 1));
    }

    /**
     * Each line of text in the list represents a single barcode.
     * Barcodes consist of an ordered list of any of six colors:
     * red (r)
     * orange (o)
     * yellow (y)
     * green (g)
     * blue (b)
     * violet (v)
     * 
     * @param barcode
     * @return
     */
    public static int calculateMinimumInstructionsToPrintBarcode(final String barcode, String sequence) {
        if (!repeated(sequence, barcode)) {
            sequence = sequence + barcode.charAt(sequence.length());
            return calculateMinimumInstructionsToPrintBarcode(barcode, sequence);
        }

        return sequence.length();
    }

    public static boolean repeated(String sequence, String barcode) {

        if (sequence.isEmpty()) {
            return false;
        }

        int index = 0;
        for (char c : barcode.toCharArray()) {
            final char cSequence = sequence.charAt(index);

            if (cSequence == '?' && c != '?') {
                sequence = sequence.substring(0, index) + c + sequence.substring(index + 1);
            }

            if (c != '?' && c != sequence.charAt(index)) {
                return false;
            }

            index++;
            if (index == sequence.length()) {
                index = 0;
            }
        }

        return true;
    }

}
