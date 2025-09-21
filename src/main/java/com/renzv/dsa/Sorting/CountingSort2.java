package com.renzv.dsa.Sorting;

public class CountingSort2 {
    static void countingSort(int[] array) {
        int size = array.length;

        // Find the maximum element to determine count array size
        int max = array[0];
        for (int i = 1; i < size; i++) {
            if (array[i] > max)
                max = array[i];
        }

        // Create count array with size (max + 1)
        int[] count = new int[max + 1];
        // Create output array
        int[] output = new int[size];

        // Initialize count array to 0 (Java does this by default)
        // Store the count of each element
        for (int i = 0; i < size; i++) {
            count[array[i]]++;
        }

        // Change count[i] so that count[i] contains the actual position of this element in output array
        for (int i = 1; i <= max; i++) {
            count[i] += count[i - 1];
        }

        // Build the output array (stable sort: fill from end for correct order)
        for (int i = size - 1; i >= 0; i--) {
            output[count[array[i]] - 1] = array[i];
            count[array[i]]--;
        }

        // Copy the output array to array[], so that array[] now contains sorted numbers
        System.arraycopy(output, 0, array, 0, size);
    }

    static void printArray(int[] arr) {
        for (int k : arr)
            System.out.print(k + " ");
        System.out.println();
    }

    public static void main(String[] args) {
        int[] array = {5, 5, 3, 3, 9, 4, 4, 1, 1};
        System.out.print("Original array is: ");
        printArray(array);

        countingSort(array);

        System.out.print("Sorted Array in Ascending Order: ");
        printArray(array);
    }
}