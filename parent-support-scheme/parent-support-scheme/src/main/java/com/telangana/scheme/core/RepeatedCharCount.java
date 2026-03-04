package com.telangana.scheme.core;

import java.util.*;
import java.util.stream.Collectors;

public class RepeatedCharCount {

    public static void main(String[] args) {
        String name="balaiahb";

        //first non repeated char

        Character characterNonRepeatedFirst = name.chars().mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(c -> c, LinkedHashMap::new, Collectors.counting()))

                .entrySet().stream().filter(c -> c.getValue() == 1)
                .findFirst().get().getKey();
        System.out.println("characterNonRepeated:: "+characterNonRepeatedFirst);

        //duplicates repeated char

        Set<Character> characterDuplicatesRepeated = name.chars().mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(c -> c, LinkedHashMap::new, Collectors.counting()))

                .entrySet().stream().filter(c -> c.getValue() > 1)
                .map(Map.Entry::getKey).collect(Collectors.toSet());

        System.out.println("characterDuplicatesRepeated:: "+characterDuplicatesRepeated);

        // find vowels

        String text="hyderabad1";
        List<Character> vowels = text.chars().mapToObj(c -> (char) c).filter(c -> "aeiou".indexOf(c) != -1).collect(Collectors.toList());

        System.out.println("vowels "+vowels);

        // not vowels  consonant

        List<Character> notVowels = text.chars().mapToObj(c -> (char) c)
                .filter(c->Character.isAlphabetic(c)) // due to this filter 1 will be removed 1
                .filter(c -> "aeiou".indexOf(c) == -1).collect(Collectors.toList());
        System.out.println("not vowels "+notVowels);

    String cities="Hyderabad chennai mumbai delhi hyderabad";





    }
}
