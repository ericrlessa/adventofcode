package com.javatorontochallenge.day3;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

/**
 * Unit test for simple App.
 */
public class AppTestPart2 {

    @Test 
    public void test_1square(){
        assertEquals(1, App.findSquaresWithRotation("/day3/part2/test11.txt"));
        assertEquals(1, App.findSquaresWithRotation("/day3/part2/test12.txt"));
        assertEquals(1, App.findSquaresWithRotation("/day3/part2/test13.txt"));
        assertEquals(1, App.findSquaresWithRotation("/day3/part2/test14.txt"));
    }

    @Test 
    public void test_6square(){
        assertEquals(6, App.findSquaresWithRotation("/day3/part2/test61.txt"));
        assertEquals(6, App.findSquaresWithRotation("/day3/part2/test62.txt"));
    }

    @Test 
    public void test_5square(){
        assertEquals(5, App.findSquaresWithRotation("/day3/part2/test51.txt"));
    }

    @Test 
    public void test_196square(){
        assertEquals(196, App.findSquaresWithRotation("/day3/part2/test196.txt"));
    }

    @Test 
    public void test_1920square(){
        assertEquals(1920, App.findSquaresWithRotation("/day3/input.txt"));
    }

    
    
}

