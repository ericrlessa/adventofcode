package com.javatorontochallenge.day9;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class AppTest {

    @Test
    public void testDay9_1(){
        assertEquals(6, App.readFile("/day9/test1.txt").length);
        assertEquals(6, App.readFile("/day9/test1.txt")[0].length);
        assertEquals(10, App.readFile("/day9/test2.txt").length);
        assertEquals(10, App.readFile("/day9/test2.txt")[0].length);
        assertEquals(3, App.readFile("/day9/testTiny.txt").length);
        assertEquals(3, App.readFile("/day9/testTiny.txt")[0].length);
        assertEquals(140, App.readFile("/day9/input.txt").length);
        assertEquals(140, App.readFile("/day9/input.txt")[0].length);
    }

    @Test
    public void testDay9_tiny(){
        assertEquals(50104l, App.calculateTimeToPrint("/day9/testTiny.txt"));
    }

    @Test
    public void testDay9_test1(){
        assertEquals(290521l, App.calculateTimeToPrint("/day9/test1.txt"));
    }

    @Test
    public void testDay9_test2(){
        assertEquals(1853455l, App.calculateTimeToPrint("/day9/test2.txt"));
    }

    @Test
    public void testDay9_testInput(){
        assertEquals(8086139415l, App.calculateTimeToPrint("/day9/input.txt"));
    }

    @Test
    public void testDay9_2_test1(){
        assertEquals(662985l, App.calculateTimeToPrintFull("/day9/test1.txt"));
    }

    @Test
    public void testDay9_2_test2(){
        assertEquals(2663193l, App.calculateTimeToPrintFull("/day9/test2.txt"));
    }

    // @Test
    // public void testDay9_2_test3(){
    //     System.out.println(App.calculateTimeToPrintFull("/day9/input.txt"));
    //     // assertEquals(2663193l, App.calculateTimeToPrintFull("/day9/input.txt"));
    // }

}