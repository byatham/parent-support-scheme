package com.telangana.scheme.core;

import java.math.BigDecimal;
import java.util.*;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.Function;
import java.util.stream.Collectors;

public class EmpSalTest {

    public static void main(String[] args) {

        List<EmpSal> employees = Arrays.asList(
                new EmpSal("Alice Henderson", new BigDecimal("125000.00")),
                new EmpSal("Bob Chen", new BigDecimal("85400.50")),
                new EmpSal("Charlie Rodriguez", new BigDecimal("42000.75")),
                new EmpSal("Diana Prince", new BigDecimal("195000.00")),
                new EmpSal("Ram Mohan", new BigDecimal("5000.00"))
        );

        Optional<BigDecimal> secondHighestSal = employees.stream().map(EmpSal::getSal)
               // .sorted(Comparator.reverseOrder())
                .sorted()
                .skip(1)
                .findFirst();

        System.out.println("secondHighestSal ::: "+secondHighestSal);


        List<Integer> list=Arrays.asList(1,2,3,4,2,1,4,5);

        System.out.println("distinct numbers ::: ");

       list.stream().distinct().forEach(System.out::print);
        System.out.println(" numbers in ascending::: ");
        list.stream().sorted(Comparator.reverseOrder()).forEach(System.out::print);

        LinkedHashMap<Integer, Long> collect = list.stream().collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));
        //.entrySet().stream().filter(c-> c.getValue()==1)

        System.out.println(collect);


        Integer duplicateValues = list.stream().collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
                .entrySet().stream().filter(c -> c.getValue() >= 1)
                .findFirst().get().getKey();

        System.out.println("duplicateValues::: "+duplicateValues);
    }

}
