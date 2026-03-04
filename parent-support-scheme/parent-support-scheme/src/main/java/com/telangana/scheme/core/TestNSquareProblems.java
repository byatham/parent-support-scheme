package com.telangana.scheme.core;

import java.util.HashSet;
import java.util.Set;

public class TestNSquareProblems {

    public static boolean hasPair(int[] nums, int target) {

        System.out.println("hasPair starts  ****** ");

        long startTime = System.nanoTime();
        long startMemory = Runtime.getRuntime().totalMemory()
                - Runtime.getRuntime().freeMemory();

        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target) {
                    return true;
                }
            }
        }

        long endTime = System.nanoTime();
        long endMemory = Runtime.getRuntime().totalMemory()
                - Runtime.getRuntime().freeMemory();

        System.out.println("Execution Time (ms): " +
                (endTime - startTime) / 1_000_000);

        System.out.println("Memory Used (bytes): " +
                (endMemory - startMemory));
        System.out.println("hasPair ends ****** ");

        return false;
    }

//Optimized Approach — Using HashSet (O(n))

    public  static boolean hasPairHashSet(int[] nums, int target) {

        System.out.println("hasPairHashSet starts  ****** ");


        long startTime = System.nanoTime();
        long startMemory = Runtime.getRuntime().totalMemory()
                - Runtime.getRuntime().freeMemory();

        Set<Integer> seen = new HashSet<>();

        for (int num : nums) {
            int complement = target - num;

            if (seen.contains(complement)) {
                return true;
            }

            seen.add(num);
        }
        long endTime = System.nanoTime();
        long endMemory = Runtime.getRuntime().totalMemory()
                - Runtime.getRuntime().freeMemory();

        System.out.println("Execution Time (ms): " +
                (endTime - startTime) / 1_000_000);

        System.out.println("Memory Used (bytes): " +
                (endMemory - startMemory));

        System.out.println("hasPairHashSet ends  ****** ");

        return false;
    }

    public static void main(String[] args) {

        int[] nums = {2, 10, 11, 15};
        int target = 9;
        boolean hasPair = hasPair(nums, target);
        System.out.println(" hasPair "+hasPair);


        boolean hasPair2 = hasPairHashSet(nums, target);
        System.out.println(" hasPair2 "+hasPair2);
    }

}
