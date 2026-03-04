package com.telangana.scheme.core;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ReducedFeature {

    public static void main(String[] args) {

        String cities="Bangalore Chennai Mumbai Delhi Hyderabad";


        List<String> logestCharCity = Arrays.stream(cities.split(" ")).reduce((a, b) -> a.length() > b.length() ? a : b).stream().collect(Collectors.toList());

        System.out.println("logestCharCity :::"+logestCharCity);
    }
}
