package com.telangana.scheme.core;

import java.util.Arrays;
import java.util.List;

public class EvenOrOdd {

    public static void main(String[] args) {

        List<Integer> num= Arrays.asList(1,3,5,7,2);

        boolean anyMatch = num.stream().anyMatch(n -> n % 2 == 0);

        System.out.println("Results :: "+anyMatch);


    }

    }
