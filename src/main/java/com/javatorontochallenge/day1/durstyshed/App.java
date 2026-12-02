package com.javatorontochallenge.day1.durstyshed;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class App {

   
    static class InputData implements Comparable<InputData> {
        private final long value;
        private long count;

        public InputData(long value) {
            this.value = value;
            this.count = 1;
        }

        public long getCount() {
            return count;
        }

        public long getValue() {
            return value;
        }

        public void incr(){
            this.count++;
        }

        @Override
        public int compareTo(InputData o) {
            return Long.compare(this.count, o.count);
        }

        @Override
        public boolean equals(Object obj) {
            return this.value == ((InputData)obj).value;
        }

        @Override
        public int hashCode() {
            return super.hashCode();
        }

    }

    public static void main(String[] args) {
        
        Map<Long, InputData> valuesMap = new HashMap<>();
        List<InputData> valuesList = new ArrayList<>();

        try(InputStream is = App.class.getResourceAsStream("/day1/input.txt")){

            BufferedReader br = new BufferedReader(new InputStreamReader(is));

            String line;
            while((line = br.readLine()) != null){

                long value = Long.parseLong(line.trim());

                InputData count = valuesMap.get(value);
                if(count == null){
                    count = new InputData(value);
                    valuesMap.put(value, count);
                    valuesList.add(count);
                }else{
                    count.incr();
                }
            }
            
        }catch(IOException e){
            System.err.println("Error reading input file");
            throw new RuntimeException(e);
        }

        valuesList.sort(Comparator.comparing(InputData::getCount).reversed());


        final int size = valuesList.size();
        final int leastCommonIndex = size - 1;
        final int leastCommonIndex2 = size - 2;
        final int leastCommonIndex3 = size - 3;
        System.out.println("List Size: " + size);

        System.out.println("1 - " + valuesList.get(0).getValue() + " with count: " + valuesList.get(0).getCount());
        System.out.println("2 - " + valuesList.get(1).getValue() + " with count: " + valuesList.get(1).getCount());
        System.out.println("3 - " + valuesList.get(2).getValue() + " with count: " + valuesList.get(2).getCount());

        System.out.println(valuesList.get(0).getValue() * valuesList.get(1).getValue() * valuesList.get(2).getValue());

        System.out.println("least common 1 - " + valuesList.get(leastCommonIndex).getValue() + " with count: " + valuesList.get(leastCommonIndex).getCount());
        System.out.println("least common 2 - " + valuesList.get(leastCommonIndex2).getValue() + " with count: " + valuesList.get(leastCommonIndex2).getCount());
        System.out.println("least common 3 - " + valuesList.get(leastCommonIndex3).getValue() + " with count: " + valuesList.get(leastCommonIndex3).getCount());

        System.out.println(valuesList.get(leastCommonIndex).getValue() * valuesList.get(leastCommonIndex2).getValue() * valuesList.get(leastCommonIndex3).getValue());
    }

    
}
