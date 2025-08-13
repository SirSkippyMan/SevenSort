/**
 * Bubble Sort
 * @author: Josh Nygaard
 * v1.0
 */

class BubbleSort {
    /**
     * bubbleSort()
     * Iterates through the array, switching neighbouring elements that
     * are out of order. If no switches occur in the last iteration, the
     * array is sorted.
     * TIME COMPLEXITY: O(n^2)
     * 
     * @param arr[] - the array that is being sorted
     */
    static void sort(int arr[]) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            boolean sorted = true; // Or so we think...
            for (int j = 0; j< n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    Utilities.swap(arr, j, j + 1);
                    sorted = false; // SIKE!
                }
            }
            if (sorted) {
                break;
            }
        }
    }
}