package com.telangana.scheme.core;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class MinAndMaxByForLoop {

     static public int  getMax(List<Integer> list)
    {
         int max=list.get(0);

      for(int i=0;i<list.size();i++)
      {
          if(list.get(i)>max)
          {
              max=list.get(i);
          }
      }
      return max;
    }

    static public int  getMin(List<Integer> list)
    {
        int min=list.get(0);

        for(int i=0;i<list.size();i++)
        {
            if(list.get(i)<=min)
            {
                min=list.get(i);
            }
        }
        return min;
    }


    static public List<Integer>  getReverseArray(List<Integer> list)
    {
   List<Integer> reverseArray=new ArrayList<>();
        for(int i=list.size()-1;i>=0;i--)
        {
            reverseArray.add(list.get(i));
        }
        return reverseArray;
    }

    static public Character  nonRepeatedChar(String text)
    {
    return  text.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(c -> c, LinkedHashMap::new, Collectors.counting()))
                .entrySet().stream().filter(c -> c.getValue() == 1)
                .findFirst().map(Map.Entry::getKey).orElseGet(null);



    }

    public static Character nonRepeatedCharForLoop(String text) {
        // LinkedHashMap to preserve insertion order
        Map<Character, Integer> charCount = new LinkedHashMap<>();

        // Count occurrences of each character
        for (char c : text.toCharArray()) {
            if (charCount.containsKey(c)) {
                charCount.put(c, charCount.get(c) + 1);
            } else {
                charCount.put(c, 1);
            }
        }

        // Find first character with count 1
        for (Map.Entry<Character, Integer> entry : charCount.entrySet()) {
            if (entry.getValue() == 1) {
                return entry.getKey();
            }
        }

        return null; // no non-repeated character found
    }


    public static void main(String[] args) {

        int max = getMax(Arrays.asList(6, 2, 3, 4, 5));
        System.out.println("max number :: "+max);



        int min = getMin(Arrays.asList(9, 2, 3, 4, 5));
        System.out.println("min number :: "+min);

        List<Integer> reverseArray = getReverseArray(Arrays.asList(9, 2, 3, 4, 5));
        System.out.println("reverseArray :: "+reverseArray);

        Character nonRepeatedChar = nonRepeatedChar("balaiah");


        System.out.println("nonRepeatedChar :: "+nonRepeatedChar);

    }



}
