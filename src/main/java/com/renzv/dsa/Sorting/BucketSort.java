package com.renzv.dsa.Sorting;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class BucketSort {
    public static void main(String[] args) {
        System.out.println("Bucket sort in Java integer array before sorting");

        int[] input = {80, 50, 30, 10, 90, 60, 0, 70, 40, 20, 50};

        // RENZ JERIK C. VILORIA
        System.out.println(Arrays.toString(input));

        bucketSort(input);

        System.out.println("integer array after sorting using bucket sort algorithm\n");
        System.out.println(Arrays.toString(input));
    }

    public static void bucketSort(int[] input) {
        if (input.length == 0) return;

        // RENZ JERIK C. VILORIA
        int max = input[0];
        for (int i = 1; i < input.length; i++) {
            if (input[i] > max) {
                max = input[i];
            }
        }

        int bucketCount = (int) Math.sqrt(input.length);
        List<Integer>[] buckets = new List[bucketCount];

        for (int i = 0; i < bucketCount; i++) {
            buckets[i] = new ArrayList<>();
        }

        // RENZ JERIK C. VILORIA
        for (int num : input) {
            int bucketIndex = (int) ((long) num * bucketCount / (max + 1));
            buckets[bucketIndex].add(num);
        }

        for (List<Integer> bucket : buckets) {
            Collections.sort(bucket);
        }

        // RENZ JERIK C. VILORIA
        int index = 0;
        for (List<Integer> bucket : buckets) {
            for (int num : bucket) {
                input[index++] = num;
            }
        }
    }
}
