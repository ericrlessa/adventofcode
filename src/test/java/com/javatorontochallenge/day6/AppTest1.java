package com.javatorontochallenge.day6;

import java.util.Map;

import org.graalvm.collections.Pair;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class AppTest1 {

    @Test 
    public void testDay6_1(){
        assertEquals(6, App.findIdInMiddleGrid("/day6/test1.txt"));
    }

    @Test 
    public void testDay6_2(){
        assertEquals(922, App.findIdInMiddleGrid("/day6/input.txt"));
    }

    @Test 
    public void testDay6_3(){
        Map<Integer, Pair<Integer, Integer>> coordinates;
        coordinates = App.defineCoordinatesGrid("/day6/input.txt",
                1, Pair.create(47, 30),
                2, Pair.create(29, 59),
                3, Pair.create(56, 35));
        assertEquals(33, coordinates.get(2026).getLeft());
        assertEquals(42, coordinates.get(2026).getRight());
    }

     @Test 
    public void testDay6_4(){
        Map<Integer, Pair<Integer, Integer>> coordinates;
        coordinates = App.defineCoordinatesGrid("/day6/test1.txt",
                1, Pair.create(11, 20),
                2, Pair.create(10, 22),
                3, Pair.create(12, 20));
        assertEquals(12, coordinates.get(7).getLeft());
        assertEquals(22, coordinates.get(7).getRight());
    }
    
}