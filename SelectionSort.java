/**
 * Selection Sort
 * @author: Josh Nygaard
 * v1.0
 */

class SelectionSort {
    /**
     * selectionSort()
     * Iterates through the array and finds smaller and smaller
     * elements, and moves them to the beginning of the array until the
     * entire array is sorted.
     * TIME COMPLEXITY: O(n^2)
     *
     * @param arr[] - the array that is being sorted
     */
    static void sort(int[] arr) {
        int n = arr.length;

        // Iterate through the entire array (should be sorted at the end
        // of this loop)
        for (int i = 0; i < n - 1; i++) {
            // Placeholder for minimum element for now
            int minIndex = i;

            // Iterate through the unsorted array to find the smallest
            // element
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j; // Found a smaller element
                }
            }

            Utilities.swap(arr, i, minIndex); // Swaps the placeholder minimum with the updated minimum
        }
    }
}