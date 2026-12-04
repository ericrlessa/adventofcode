package com.javatorontochallenge.day4;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class AppTest1 {

    @Test 
    public void testDay4_1(){
        assertEquals(3, App.calculateMinimumInstructionsToPrintBarcode("rgbrgbrgbr"));
    }
    
    @Test 
    public void testDay4_2(){
        assertEquals(2, App.calculateMinimumInstructionsToPrintBarcode("?rv"));
    }

    @Test 
    public void testDay4_3(){
        assertEquals(5, App.calculateMinimumInstructionsToPrintBarcode("o??v???y"));
    }

    @Test 
    public void testDay4_4(){
        assertEquals(4, App.calculateMinimumInstructionsToPrintBarcode("??bg?v??"));
    }

    @Test 
    public void testDay4_5(){
        assertEquals(1, App.calculateMinimumInstructionsToPrintBarcode("??b?????"));
    }

    @Test 
    public void testDay4_6(){
        assertEquals(1, App.calculateMinimumInstructionsToPrintBarcode("???"));
    }

    @Test 
    public void testDay4_7(){
        assertEquals(16, App.calculateMinimumInstructionsToPrintBarcodeFromFile("/day4/input.txt"));
    }
    
    @Test 
    public void testDay4_8(){
        assertEquals(7874, App.calculateMinimumInstructionsToPrintBarcodeFromFile("/day4/inputOficial.txt"));
    }


}

