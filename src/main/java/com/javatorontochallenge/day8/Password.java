package com.javatorontochallenge.day8;

public class Password {

    private String seed;
    private int start;
    private int length;

    public Password(String seed, int start, int length){
        this.seed = seed;
        this.start = start;
        this.length = length;
    }

    public String get(){
        String expandedSeed = expandSeedToTheStartPoint();
        return expandedSeed.substring(this.start - 1, this.start - 1 + this.length);
    }

    String expandSeedToTheStartPoint() {
        StringBuilder newSeed = new StringBuilder(this.seed);
        for(int i = 0; i < this.start; i++){
            for(int j = i*2; j >= i; j--){
                newSeed.append(newSeed.charAt(j));
            }
        }
        return newSeed.toString();
    }


}
