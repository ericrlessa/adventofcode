package com.javatorontochallenge.day8;

import java.util.ArrayList;
import java.util.List;

public class Password {

    private String seed;
    private int start;
    private int length;
    private long start2;

    public Password(String seed, int start, int length){
        this.seed = seed;
        this.start = start;
        this.length = length;
        this.start2 = 100000000000000l + this.start;
    }

    public String get(){
        return get(this.start);
    }

    public String getPart2(){
        return get(this.start2);
    }

    private String get(long start){

       PasswordGeneratedStep passwordGeneratedStep = discoverStepPasswordGenerated(start);

       int lastStep = passwordGeneratedStep.steps.getLast();
       String seedExpanded = expandSeedTo(2 * lastStep - 1 + this.seed.length());
       StringBuilder result = new StringBuilder();
       for(int step : passwordGeneratedStep.steps){
           String partExtractedFromStep = seedExpanded.substring(step - 1, 2 * step - 1);
           result.append(reverseOrder(partExtractedFromStep));
       }

       String resultAfterStartPoint = result.substring(result.length() - passwordGeneratedStep.sizeOverLength - 1, result.length());
       return resultAfterStartPoint.substring(0, this.length);
    }

    String reverseOrder(String s){
        StringBuilder news = new StringBuilder();

        for(int i = s.length() - 1; i >= 0; i--){
            news.append(s.charAt(i));
        }

        return news.toString();
    }

    record PasswordGeneratedStep(List<Integer> steps, int sizeOverLength){}

    PasswordGeneratedStep discoverStepPasswordGenerated(long start){
        int step = 1;
        long seedSize = this.seed.length() + step;
        List<Integer> steps = new ArrayList<>();
        
        while(seedSize <= start + this.length){
            step++;
            seedSize=seedSize+step;

            if(seedSize >= start){
                steps.add((int)step);
            }
        }
        steps.sort(Integer::compare);

        final long sizeOverLength = seedSize - start;

        return new PasswordGeneratedStep(steps, (int)sizeOverLength);
    }

    String expandSeedTo(int end) {
        StringBuilder newSeed = new StringBuilder(this.seed);
        for(int i = 0; newSeed.length() < end; i++){
            for(int j = i*2; j >= i; j--){
                newSeed.append(newSeed.charAt(j));
            }
        }        

        return newSeed.toString();
    }

}
