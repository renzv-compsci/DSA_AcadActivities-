package com.renzv.dsa.Sorting;

public class CountingSort2 {
    static void countingSort(int[] array) {
        int size = array.length;

        // RENZ JERIK C. VILORIA
        int max = array[0];
        for (int i = 1; i < size; i++) {
            if (array[i] > max)
                max = array[i];
        }
        int[] count = new int[max + 1];
        int[] output = new int[size];

        for (int i = 0; i < size; i++) {
            count[array[i]]++;
        }

        // RENZ JERIK C. VILORIA
        for (int i = 1; i <= max; i++) {
            count[i] += count[i - 1];
        }

        for (int i = size - 1; i >= 0; i--) {
            output[count[array[i]] - 1] = array[i];
            count[array[i]]--;
        }

        System.arraycopy(output, 0, array, 0, size);
    }

    static void printArray(int[] arr) {
        for (int k : arr)
            System.out.print(k + " ");
        System.out.println();
    }

    // RENZ JERIK C. VILORIA
    public static void main(String[] args) {
        int[] array = {5, 5, 3, 3, 9, 4, 4, 1, 1};
        System.out.print("Original array is: ");
        printArray(array);

        countingSort(array);

        System.out.print("Sorted Array in Ascending Order: ");
        printArray(array);
    }
}