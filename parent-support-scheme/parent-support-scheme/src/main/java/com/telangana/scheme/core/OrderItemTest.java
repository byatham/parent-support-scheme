package com.telangana.scheme.core;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class OrderItemTest
{

    public static void main(String[] args) {

        Item item1 = new Item("Mobile","Electronics");
        Item item2 = new Item("Laptop","Electronics");
        Item item3 = new Item("Rice","Grocery");
        Item item4 = new Item("Wheat","Grocery");

        Order order1 = new Order(Arrays.asList(item1, item2));
        Order order2 = new Order(Arrays.asList(item3, item4));

        List<Order> orders = Arrays.asList(order1, order2);


        Map<String, List<String>> report = orders.stream()
                .flatMap(order -> order.getItems().stream())   // flatten items
                .collect(Collectors.groupingBy(
                        Item::getCategory,                     // group by category
                        Collectors.mapping(
                                Item::getName,                 // extract item names
                                Collectors.toList()
                        )
                ));

        System.out.println("report:: "+report);

    }
}
