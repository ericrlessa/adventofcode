package com.javatorontochallenge.day5;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class App {

    public static void main(String[] args) {
        
        List<MicrowaveButton> buttonsFunctions = extractButtonsFunctions("[oct] [0->7] [1->9] [bksp] [*9] [/2] [4] [9] [*8]");
        
        Set<Integer> result = new HashSet<>();
        pressAllUnlimited(buttonsFunctions, result, 0, new HashSet<>());

        System.out.println("Result: " + result.stream().mapToInt(Integer::intValue).sum());
    }

    public static Integer pressAllUnlimited(String buttons){
        List<MicrowaveButton> buttonsFunctions = extractButtonsFunctions(buttons);
        
        Set<Integer> result = new HashSet<>();
        pressAllUnlimited(buttonsFunctions, result, 0, new HashSet<>());

        return result.stream().mapToInt(Integer::intValue).sum();
    }

    public static void pressAllUnlimited(List<MicrowaveButton> buttonsFunctions, Set<Integer> numbers, Integer currentValue, Set<Integer> memo){

        if(currentValue.compareTo(9999) > 0 || memo.contains(currentValue)){
            return;
        }

        memo.add(currentValue);

        for(MicrowaveButton b : buttonsFunctions){
            int v = b.press(currentValue);
            
            if(v <= 9999){
                numbers.add(v);
                pressAllUnlimited(buttonsFunctions, numbers, v, memo);
            }
        }

    }

    public static long pressAllThreeButtonsSequences(String buttons){
        List<MicrowaveButton> buttonsFunctions = extractButtonsFunctions(buttons);
        Set<Long> numbers = new HashSet<>();

        for(int i = 0; i < buttonsFunctions.size(); i++){
            int b1 = buttonsFunctions.get(i).press(0);
            numbers.add(Long.valueOf(b1));
            for(int j = 0; j < buttonsFunctions.size(); j++){
                long b2 = buttonsFunctions.get(j).press(0);
                numbers.add(b2);

                int b1b2 = buttonsFunctions.get(j).press(b1);
                numbers.add(Long.valueOf(b1b2));

                for(int k = 0;  k < buttonsFunctions.size(); k++){
                    long b3 = buttonsFunctions.get(k).press(0);
                    numbers.add(b3);

                    long b1b2b3 = buttonsFunctions.get(k).press(b1b2);
                    numbers.add(b1b2b3);
                }
            }   
        }

        return numbers.stream().mapToLong(Long::longValue).sum();
    }

    public static  List<MicrowaveButton> extractButtonsFunctions(String buttons){
        try (Scanner s = new Scanner(buttons).useDelimiter("[\\s]")) {
            List<MicrowaveButton> buttonsList = new ArrayList<>();
            while(s.hasNext()){
                String buttonPressed = extractButtonPressed(s.next());
                
                buttonsList.add(fancyMicrowaveFunctional(buttonPressed));
            }

            return buttonsList;
        }
    }

    private static String extractButtonPressed(String token) {
        return token.replace("[", "").replace("]", "");
    }

    public interface MicrowaveButton{

        public Integer press(Integer value);

    }

    private static MicrowaveButton fancyMicrowaveFunctional(final String button) {
        
        return switch (button) {
            case String t when t.startsWith("*") -> v -> v * Integer.valueOf(t.substring(1));
            case String t when t.startsWith("/") -> v -> v / Integer.valueOf(t.substring(1));
            case String t when t.contains("->") -> v ->
                {
                    String a = t.split("->")[0];
                    String b = t.split("->")[1];
                    v = Integer.valueOf(String.valueOf(v).replace(a, b));
                    return v;
                };
            case String t when t.equals("oct") -> v -> Integer.valueOf(Integer.toOctalString(v));
            case String t when t.equals("bksp") -> v ->
                {
                    if(v >= 0 && v <= 9){
                        return v;
                    }
                    String totalS = String.valueOf(v);
                    return Integer.valueOf(totalS.substring(0, totalS.length() - 1));
                };
            default -> v -> {
                if(v == 0){
                    return Integer.valueOf(button);
                }else{
                    return Integer.valueOf(v + "" + button);
                }
            };
        };
    }

}
