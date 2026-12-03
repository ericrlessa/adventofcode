package com.javatorontochallenge.day3;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

/**
 * Unit test for simple App.
 */
public class AppTest {

    @Test 
    public void test_1square(){
        assertEquals(1, App.findSquares("/day3/test11.txt"));
        assertEquals(1, App.findSquares("/day3/test12.txt"));
        assertEquals(1, App.findSquares("/day3/test13.txt"));
        assertEquals(1, App.findSquares("/day3/test14.txt"));
    }

    @Test 
    public void test_2square(){
        assertEquals(2, App.findSquares("/day3/test21.txt"));
        assertEquals(2, App.findSquares("/day3/test22.txt"));
        assertEquals(2, App.findSquares("/day3/test23.txt"));
        assertEquals(2, App.findSquares("/day3/test24.txt"));
    }

    @Test 
    public void test_5square(){
        assertEquals(5, App.findSquares("/day3/test51.txt"));
    }

    @Test 
    public void test_30square(){
        assertEquals(30, App.findSquares("/day3/test30.txt"));
    }

    @Test 
    public void test_374square(){
        assertEquals(374, App.findSquares("/day3/input.txt"));
    }

    @Test 
    public void test_6square(){
        assertEquals(5, App.findSquares("/day3/test52.txt"));
    }

    
}

