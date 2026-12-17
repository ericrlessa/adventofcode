package com.javatorontochallenge.day8;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class AppTest {

   @Test 
    public void testDay8_1(){
      Password p = new Password("abcde", 60, 8);
      assertEquals("dceacbed", p.get());
    }

    @Test 
    public void testDay8_2(){
      Password p = new Password("bwqmgcjh", 1334, 16);
      assertEquals("wwqbhmqjcgmbhjcg", p.get());
    }

    @Test
    public void testDay8_reverseOrder(){
      assertEquals("edcba", new Password(null, 0, 0).reverseOrder("abcde"));
    }

    @Test 
    public void testDay8_part2_1(){
      Password p = new Password("abcde", 60, 8);
      assertEquals("edebcaac", p.getPart2());
    }

    @Test 
    public void testDay8_part2_2(){
      Password p = new Password("bwqmgcjh", 1334, 16);
      assertEquals("hjcmgwqbhjjqmgwq", p.getPart2());
    }

}

