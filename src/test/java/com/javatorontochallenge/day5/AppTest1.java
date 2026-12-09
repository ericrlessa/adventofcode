package com.javatorontochallenge.day5;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class AppTest1 {

    @Test 
    public void testDay5_1(){
        assertEquals(4268, App.pressAllThreeButtonsSequences("[9] [*9] [/2] [1->9] [oct] [bksp]"));
    }

    @Test 
    public void testDay5_2(){
        assertEquals(29137, App.pressAllThreeButtonsSequences("[oct] [0->7] [1->9] [bksp] [*9] [/2] [4] [9] [*8]"));
    }

}