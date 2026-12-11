package com.javatorontochallenge.day6;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

import com.javatorontochallenge.day6.App.Point;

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
        Map<Integer, Point> coordinates;
        coordinates = App.defineCoordinatesGrid("/day6/input.txt",
                1, Point.create(47, 30),
                2, Point.create(29, 59),
                3, Point.create(56, 35));
        assertEquals(33, coordinates.get(2026).x());
        assertEquals(42, coordinates.get(2026).y());
    }

     @Test 
    public void testDay6_4(){
        Map<Integer, Point> coordinates;
        coordinates = App.defineCoordinatesGrid("/day6/test1.txt",
                1, Point.create(11, 20),
                2, Point.create(10, 22),
                3, Point.create(12, 20));
        assertEquals(12, coordinates.get(7).x());
        assertEquals(22, coordinates.get(7).y());
    }
    
}