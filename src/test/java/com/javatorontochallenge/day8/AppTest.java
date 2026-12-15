package com.javatorontochallenge.day8;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class AppTest {


    @Test 
    public void testDay8_expandSeedToTheStartPoint1(){
      Password p = new Password("abcde", 10, 8);
      assertEquals("abcdeacbedccaedebcaecdebcaaccdebcdeaccdebbedeaccdeacbedeaccd", p.expandSeedToTheStartPoint());
    }

    @Test 
    public void testDay8_expandSeedToTheStartPoint2(){
      Password p = new Password("abcde", 11, 8);
      assertEquals("abcdeacbedccaedebcaecdebcaaccdebcdeaccdebbedeaccdeacbedeaccdceacbedeacc", p.expandSeedToTheStartPoint());
    }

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

}