package com.renzv.dsa.Sorting;
// Renz Viloria COM 241
public class QuickSort {

    // Partition function: places pivot element at correct position
    static int partition(int arr[], int low, int high) {
        int pivot = arr[high]; // choose last element as pivot
        int i = low - 1; // index of smaller element

        for (int j = low; j < high; j++) {
            if (arr[j] < pivot) {
                // if current element < pivot, place it on left
                i++;
                // swap arr[i] and arr[j]
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        // place pivot at correct position
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        return i + 1; // return pivot index
    }

    // Recursive QuickSort utility
    static void quickSortUtil(int arr[], int low, int high) {
        if (low < high) {
            int pivot = partition(arr, low, high); // partition the array
            quickSortUtil(arr, low, pivot - 1);    // sort elements before partition
            quickSortUtil(arr, pivot + 1, high);   // sort elements after partition
        }
    }

    // Public QuickSort function
    static void quickSort(int arr[]) {
        quickSortUtil(arr, 0, arr.length - 1);
    }

    public static void main(String[] args) {
        // Example usage
        int[] arr = {64, 25, 12, 22, 11};
        quickSort(arr);

        // Print sorted array
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}