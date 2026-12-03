package com.javatorontochallenge.day3;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

public class App {

    public static void main(String[] args) {
        findSquaresWithRotation("/day3/input.txt");
    }

    public static int findSquares(String file) {
        return findSquares(file, false);
    }

    public static int findSquaresWithRotation(String file) {
        return findSquares(file, true);
    }

    private static int findSquares(String file, boolean rotation) {
        try (InputStream is = App.class.getResourceAsStream(file)) {

            BufferedReader br = new BufferedReader(new InputStreamReader(is));

            String line = br.readLine();
            line = line.trim();
            final int size = line.length();

            boolean[][] mat = new boolean[size][size];

            for (int i = 0; i < size; i++) {
                if (i > 0) {
                    line = br.readLine();
                    line = line.trim();
                }

                for (int j = 0; j < size; j++) {
                    mat[i][j] = line.charAt(j) == '#';
                }
            }
            int totalSquares = getTotalSquares(size, mat, rotation);

            System.out.println("Total squares: " + totalSquares);

            return totalSquares;

        } catch (IOException e) {
            System.err.println("Error reading input file");
            throw new RuntimeException(e);
        }
    }

    private static int getTotalSquares(final int size, boolean[][] mat, boolean countRotation) {
        int totalSquares = 0;
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {

                for (int k = j + 1; k < size && k - j + i < size; k++) {
                    
                    final int distanceBetweenVertices = k - j;
                    final int bottomLineVertices = distanceBetweenVertices + i;

                    if (mat[i][j] &&
                            mat[i][k] &&
                            mat[bottomLineVertices][k] &&
                            mat[bottomLineVertices][j]) {
                        totalSquares++;
                    }

                    if (countRotation) {
                        if (distanceBetweenVertices > 1) {
                            for (int l = j, rotation = 1; l < k - 1
                                    && j + rotation < size
                                    && i + rotation < size
                                    && k - rotation >= 0
                                    && bottomLineVertices - rotation >= 0; l++, rotation++) {
                                if (mat[i][j + rotation] &&
                                        mat[i + rotation][k] &&
                                        mat[bottomLineVertices][k - rotation] &&
                                        mat[bottomLineVertices - rotation][j]) {
                                    totalSquares++;
                                }
                            }
                        }
                    }

                }

            }
        }
        return totalSquares;
    }

}
