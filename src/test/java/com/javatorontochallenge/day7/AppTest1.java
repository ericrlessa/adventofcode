package com.javatorontochallenge.day7;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class AppTest1 {

    @Test 
    public void testDay7_1(){
        Instruction.Coordinate c = App.findShovelCoordinate("/day7/test.txt");
       assertEquals(10185, c.latitude());
       assertEquals(13797, c.longitude());
    }
    
    @Test 
    public void testDay7_2(){
       Instruction a = Instruction.create("A is at 10606,13707");
       assertEquals(10606, a.at().latitude());
       assertEquals(13707, a.at().longitude());

       
       Instruction b = Instruction.create("B is +17,-161 from A");
       Instruction.Coordinate bCoordinate = b.from(a.at());
       assertEquals(10623, bCoordinate.latitude());
       assertEquals(13546, bCoordinate.longitude());

       Instruction e = Instruction.create("E is at 10379,13888");
       assertEquals(10379, e.at().latitude());
       assertEquals(13888, e.at().longitude());

       Instruction f = Instruction.create("F is at 9960,13817");
       assertEquals(9960, f.at().latitude());
       assertEquals(13817, f.at().longitude());

       Instruction d = Instruction.create("D is between E and B");
       Instruction.Coordinate dCoordinate = d.between(e.at(), bCoordinate);
       assertEquals(10501, dCoordinate.latitude());
       assertEquals(13717, dCoordinate.longitude());

    }

    @Test 
    public void testDay7_3(){
       Instruction.Coordinate c = App.findShovelCoordinate("/day7/input.txt");
       assertEquals(17147, c.latitude());
       assertEquals(16737, c.longitude());
    }

    
}