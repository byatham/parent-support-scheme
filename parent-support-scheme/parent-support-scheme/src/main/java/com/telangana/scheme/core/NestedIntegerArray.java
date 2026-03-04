package com.telangana.scheme.core;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class NestedIntegerArray {

    public static void main(String[] args) {


        List<List<Integer>> nestedList = Arrays.asList(
                Arrays.asList(1, 2, 3,1),
                Arrays.asList(4, 5, 6,5)
        );

        nestedList.stream().flatMap(List::stream).forEach(System.out::println);

        Set<Integer> uniqueElementsFromNestedArray = nestedList.stream().flatMap(List::stream).collect(Collectors.toSet());

        System.out.println("uniqueElementsFromNestedArray :::"+uniqueElementsFromNestedArray);


    }

}
