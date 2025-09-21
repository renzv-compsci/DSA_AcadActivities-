package com.renzv.dsa.Sorting;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class RadixSort {
     public static void main(String[] args) {
        System.out.println("Radix sort in Java");
        
        int[] input = {181, 51, 11, 33, 11, 39, 60, 2, 27, 24, 12};
        // RENZ JERIK C. VILORIA
        System.out.println("An integer array before sorting");
        System.out.println(Arrays.toString(input));
        
        radixSort(input);
        
        // RENZ JERIK C. VILORIA
        System.out.println("Sorting an int array using radix sort algorithm");
        System.out.println(Arrays.toString(input));
    }
    
    public static void radixSort(int[] input) {
        final int RADIX = 10;
        
        List<Integer>[] bucket = new ArrayList[RADIX];
        
        // RENZ JERIK C. VILORIA
        for (int i = 0; i < bucket.length; i++) {
            bucket[i] = new ArrayList<Integer>();
        }
        
        boolean maxLength = false;
        int tmp = -1, placement = 1;
        
        while (!maxLength) {
            maxLength = true;
            
            for (Integer i : input) {
                tmp = i / placement;
                bucket[tmp % RADIX].add(i);
                
                if (maxLength && tmp > 0) {
                    maxLength = false;
                }
            }
            // RENZ JERIK C. VILORIA
            int a = 0;
            for (int b = 0; b < RADIX; b++) {
                for (Integer i : bucket[b]) {
                    input[a++] = i;
                }
                bucket[b].clear();
            }
            // RENZ JERIK C. VILORIA
            placement *= RADIX;
        }
    }
}