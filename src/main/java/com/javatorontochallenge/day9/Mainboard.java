package com.javatorontochallenge.day9;

import java.util.Arrays;


public class Mainboard {


    private char[][] grid;
    private int lastI;
    private int lastJ;

    public Mainboard(char[][] grid){
        this.grid = grid;
        this.lastI = grid.length - 1;
        this.lastJ = grid[0].length - 1;
    }

    public long calculateTimeToPrint(){
        deduceShapeTraces();
        int[][] factors = calculateFactor();

        long result = 0;
        for(int i = 0; i < grid.length; i++){
            for(int j = 0; j < grid[0].length; j++){
                final int time = getTime(i, j);
                final int factor = factors[i][j];
                result += (time * factor);
            }
        }

        System.out.println(Arrays.deepToString(this.grid));

        return result;
    }

    int getTime(int i, int j){
        switch(this.grid[i][j]){
            case Trace.VERTICAL_TRACE:
                return Trace.Time.VERTICAL_TRACE;
            case Trace.HORIZONTAL_TRACE:
                return Trace.Time.HORIZONTAL_TRACE;
            case Trace.Corner.BELOW_RIGHT:
                return Trace.Time.BELOW_RIGHT;
            case Trace.Corner.BELOW_LEFT:
                return Trace.Time.BELOW_LEFT;
            case Trace.Corner.ABOVE_RIGHT:
                return Trace.Time.ABOVE_RIGHT;
            case Trace.Corner.ABOVE_LEFT:
                return Trace.Time.ABOVE_LEFT;
            default:
                return 0;
        }
    }

    void deduceShapeTraces(){
        for(int i = 0; i < grid.length; i++){
            for(int j = 0; j < grid[0].length; j++){
                deduce(i, j);
            }
        }
    }

    void deduce(int i, int j) {
        if(i < 0 || i > this.lastI ||
           j < 0 || j > this.lastJ
        ){
            return;
        }

        if(isDamaged(i, j)){
            TraceStatus above = above(i, j);
            TraceStatus below = below(i, j);
            TraceStatus left = left(i, j);
            TraceStatus right = right(i, j);

            final boolean aboveBelow = above.available && below.available && !(left.available || right.available);
            final boolean leftRight = left.available && right.available && !(above.available || below.available);
            final boolean belowRight = below.available && right.available && !(above.available || left.available);
            final boolean belowLeft = below.available && left.available && !(above.available || right.available);
            final boolean aboveLeft = above.available && left.available && !(below.available || right.available);
            final boolean aboveRight = above.available && right.available && !(below.available || left.available);

            final boolean adjacentLeftRight = left.validTrace && right.validTrace;
            final boolean adjacentAboveBelow = above.validTrace && below.validTrace;
            final boolean adjacentBelowRight = below.validTrace && right.validTrace;
            final boolean adjacentBelowLeft = below.validTrace && left.validTrace;
            final boolean adjacentAboveLeft = above.validTrace && left.validTrace;
            final boolean adjacentAboveRight = above.validTrace && right.validTrace;

            if(aboveBelow || adjacentAboveBelow){
                grid[i][j] = Trace.VERTICAL_TRACE;
                review(i, j);
            }else if(leftRight || adjacentLeftRight){
                grid[i][j] = Trace.HORIZONTAL_TRACE;
                review(i, j);
            }else if(belowRight || adjacentBelowRight){
                grid[i][j] = Trace.Corner.BELOW_RIGHT;
                review(i, j);
            }else if(belowLeft || adjacentBelowLeft){
                grid[i][j] = Trace.Corner.BELOW_LEFT;
                review(i, j);
            }else if(aboveLeft || adjacentAboveLeft){
                grid[i][j] = Trace.Corner.ABOVE_LEFT;
                review(i, j);
            }else if(aboveRight || adjacentAboveRight){
                grid[i][j] = Trace.Corner.ABOVE_RIGHT;
                review(i, j);
            }
        }
    }

    void review(int i, int j) {
        deduce(i-1, j);
        deduce(i+1, j);
        deduce(i, j-1);
        deduce(i, j+1);
    }

    record TraceStatus(boolean available, boolean isDamaged, boolean validTrace){}

    TraceStatus above(int i, int j){
        if(i == 0){
            return new TraceStatus(false, false, false);
        }

        boolean validTrace = this.grid[i-1][j] == Trace.VERTICAL_TRACE
            || this.grid[i-1][j] == Trace.Corner.BELOW_LEFT
            || this.grid[i-1][j] == Trace.Corner.BELOW_RIGHT;
        
        boolean isDamaged = isDamaged(i-1, j);

        boolean available = validTrace || isDamaged;

        return new TraceStatus(available, isDamaged, validTrace);
    }

    TraceStatus below(int i, int j){
        if(i == this.lastI){
            return new TraceStatus(false, false, false);
        }

        final int below = i+1; 

        boolean validTrace = this.grid[below][j] == Trace.VERTICAL_TRACE
            || this.grid[below][j] == Trace.Corner.ABOVE_LEFT
            || this.grid[below][j] == Trace.Corner.ABOVE_RIGHT;

        boolean isDamaged = isDamaged(below, j);

        boolean available = validTrace || isDamaged;

        return new TraceStatus(available, isDamaged, validTrace);
    }

    TraceStatus left(int i, int j){
        if(j == 0){
            return new TraceStatus(false, false, false);
        }

        final int left = j - 1;

        boolean validTrace = this.grid[i][left] == Trace.HORIZONTAL_TRACE
            || this.grid[i][left] == Trace.Corner.ABOVE_RIGHT
            || this.grid[i][left] == Trace.Corner.BELOW_RIGHT;

        boolean isDamaged = isDamaged(i, left);

        boolean available = validTrace || isDamaged;

        return new TraceStatus(available, isDamaged, validTrace);
    }

    TraceStatus right(int i, int j){
        if(j == this.lastJ){
            return new TraceStatus(false, false, false);
        }

        final int right = j + 1;

        boolean validTrace = this.grid[i][right] == Trace.HORIZONTAL_TRACE
            || this.grid[i][right] == Trace.Corner.ABOVE_LEFT
            || this.grid[i][right] == Trace.Corner.BELOW_LEFT;

        boolean isDamaged = isDamaged(i, right);

        boolean available = validTrace || isDamaged;

        return new TraceStatus(available, isDamaged, validTrace);
     
    }

    boolean isDamaged(int i, int j){
        return this.grid[i][j] == Trace.DAMAGE;
    }

    boolean isObstruction(int i, int j){
        return this.grid[i][j] == Trace.OBSTRUCTION;
    }

    int[][] calculateFactor(){

        int[][] result = new int[this.grid.length][this.grid[0].length];

        final int factorLeft = 1000;        
        for(int i = 0; i < grid.length; i++){
            int acc = 0;
            for(int j = 0; j < grid[0].length; j++){
                result[i][j] += 1;
                result[i][j] += acc;
                acc += factorLeft;
            }
        }

        final int factorAbove = 1;        
        for(int j = 0; j < grid[0].length; j++){
            int acc = 0;
            for(int i = 0; i < grid.length; i++){
                result[i][j] += acc;
                acc += factorAbove;
            }
        }

        return result;
    }

}