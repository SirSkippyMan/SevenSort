/**
 * Quick Sort
 * @author: Josh Nygaard
 * v1.0
 */

import java.util.Random;

class QuickSort {
    /**
     * partition()
     * USED BY QUICKSORT - all elements that are greater than the pivot
     * go to the right side of the array, and all elements that are less
     * than the pivot go to the right side of the array.
     * 
     * @param arr[] - the array that is being sorted
     * @param min - the minimum index
     * @param max - the maximum index
     */
    private static int partition(int arr[], int min, int max) {
        Random rand = new Random();
        int pivotIndex = rand.nextInt(max - min + 1) + min;
        Utilities.swap(arr, pivotIndex, max);
        int pivot = arr[max];
        int index = min - 1;

        for (int i = min; i < max; i++) {
            if (arr[i] <= pivot) {
                index++;
                Utilities.swap(arr, index, i);
            }
        }

        Utilities.swap(arr, index + 1, max);

        return index + 1;
    }

    /**
     * quickSort()
     * This sorting algorithm generates a pivot, partitions it, and calls
     * itself recursively until the array is sorted.
     * TIME COMPLEXITY: O(n log n)
     * 
     * @param arr[] - the array that is being sorted
     * @param min - the minimum index (required for recursion)
     * @param max - the maximum index (required for recursion)
     */
    static void sort(int arr[], int min, int max) {
        if (min < max) {
            int pivot = partition(arr, min, max);

            // Recursively calls itself until the array is sorted.
            sort(arr, min, pivot - 1);
            sort(arr, pivot + 1, max);
        }
    }
}