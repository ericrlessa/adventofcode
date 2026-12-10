package com.javatorontochallenge.day6;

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

    
}