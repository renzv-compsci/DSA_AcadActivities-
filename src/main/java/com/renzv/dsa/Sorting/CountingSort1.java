package com.renzv.dsa.Sorting;

import java.util.Arrays;

public class CountingSort1 {
    public static void main (String[] args) {
        
        System.out.println("Counting Sort in Java");

        int[] input = {60, 40, 30, 20, 10, 40, 30, 60, 20, 40, 30, 40};
        int k = 60;

        System.out.println("Integer array before sorting");
        System.out.println(Arrays.toString(input));

        countingSort(input, k);

        System.out.println("Integer array after sorting using counting sort algorithm");
        System.out.println(Arrays.toString(input));
    }
    public static void countingSort(int[] input, int k) {
            
            int counter[] = new int[k + 1];

            for (int i : input) {
                counter[i]++;
            }

            int ndx = 0;
            for (int i = 0; i  < counter.length; i++) {
                while (0 < counter[i]) {
                    input[ndx++] = k;
                    counter[k]--;
                }
            }
        }
}
