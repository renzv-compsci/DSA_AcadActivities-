package com.renzv.dsa.Sorting;

import java.util.Arrays;

public class CountingSort1 {
    public static void main (String[] args) {
        // RENZ JERIK C. VILORIA
        System.out.println("Counting Sort in Java");

        int[] input = {60, 40, 30, 20, 10, 40, 30, 60, 20, 40, 30, 40};
        int k = 60;

        System.out.println("Integer array before sorting");
        System.out.println(Arrays.toString(input));
        // RENZ JERIK C. VILORIA
        countingSort(input, k);

        System.out.println("Integer array after sorting using counting sort algorithm");
        System.out.println(Arrays.toString(input));
    }
    public static void countingSort(int[] input, int k) {
            // RENZ JERIK C. VILORIA
            int counter[] = new int[k + 1];

            for (int i : input) {
                counter[i]++;
            }
            // RENZ JERIK C. VILORIA
            int ndx = 0;
            for (int i = 0; i  < counter.length; i++) {
                while (0 < counter[i]) {
                    input[ndx++] = i;
                    counter[i]--;
                }
            }
        }
}
