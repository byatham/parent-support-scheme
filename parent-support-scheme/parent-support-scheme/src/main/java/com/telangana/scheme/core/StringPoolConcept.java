package com.telangana.scheme.core;

public class StringPoolConcept {

    public static void main(String[] args) {

        String city="bangalore";
        String city1="Bangalore";
        String city2=city1.intern();


        System.out.println(city==city1);

        System.out.println("Content comparison: "+city.equals(city1));

        System.out.println(city1==city2);





    }
}
