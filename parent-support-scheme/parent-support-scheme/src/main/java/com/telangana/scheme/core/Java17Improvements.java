package com.telangana.scheme.core;

import java.util.Arrays;
import java.util.List;

public class Java17Improvements {

    public static void main(String[] args) {

        List<String> names= Arrays.asList("Balaiah","Nagaiah", "Chennaiah", "John","Deep");

        List<String> list = names.stream().filter(n -> n.length() > 5).map(n -> n.toUpperCase()).toList();

        System.out.println("after stream in java 17 :: "+list);

    }

}
