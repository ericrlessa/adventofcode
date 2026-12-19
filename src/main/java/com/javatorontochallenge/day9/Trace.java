package com.javatorontochallenge.day9;

public interface Trace {

    char      OBSTRUCTION = '#';
    char           DAMAGE = '.';
    char   VERTICAL_TRACE = '|';
    char HORIZONTAL_TRACE = '-';

    interface Corner{
        char  BELOW_RIGHT = 'F';
        char   BELOW_LEFT = '7';
        char  ABOVE_RIGHT = 'L';
        char   ABOVE_LEFT = 'J';
    }

    interface Time{
        int   VERTICAL_TRACE = 2;
        int HORIZONTAL_TRACE = 3;
        int      BELOW_RIGHT = 5;
        int       BELOW_LEFT = 7;
        int      ABOVE_RIGHT = 11;
        int       ABOVE_LEFT = 13;
    }

}