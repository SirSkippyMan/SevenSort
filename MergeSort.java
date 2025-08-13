/**
 * Merge Sort
 * @author: Josh Nygaard
 * v1.0
 */

class MergeSort {
    /**
     * mergeSort()
     * This algorithm recursively divides an array up into smaller
     * parts, sorts them, and merges the sorted portions together until
     * the entire array is put together and sorted.
     * TIME COMPLEXITY: O(n log n)
     * 
     * @param arr[] - the array that is being sorted
     * @param left - the leftmost index of the array (required for
     * recursion)
     * @param right - the rightmost index of the array (required for
     * recursion)
     */
    static void sort(int arr[], int left, int right) {
        if (left < right) {
            int mid = left + (right - left) / 2;

            // Recursively breaks down the array and then merges them.
            sort(arr, left, mid);
            sort(arr, mid + 1, right);

            merge(arr, left, mid, right); // Merge the sorted subarrays.
        }
    }

    /**
     * merge()
     * USED BY MERGESORT - merges two subarrays of a larger array.
     * 
     * @param arr[] - the array that is being sorted
     * @param left - the leftmost element of the array
     * @param mid - the middle of the larger array (the rightmost element
     * of the left array)
     * @param right - the rightmost element of the larger array
     */
    private static void merge(int arr[], int left, int mid, int right) {
        // Lengths of the two subarrays.
        int length1 = mid - left + 1;
        int length2 = right - mid;

        // Temporary subarrays to work with.
        int leftArr[] = new int[length1];
        int rightArr[] = new int[length2];

        // Copy the subarray data into the placeholders.
        for (int i = 0; i < length1; i++) {
            leftArr[i] = arr[left + i];
        }
        for (int i = 0; i < length2; i++) {
            rightArr[i] = arr[mid + i + 1];
        }

        // Initialize the indices of the subarrays and merged array.
        int i = 0; // Left subarray
        int j = 0; // Right subarray
        int k = left; // Merged array

        // Merge the arrays.
        while (i < length1 && j < length2) {
            if (leftArr[i] <= rightArr[j]) {
                arr[k++] = leftArr[i++];
            } else {
                arr[k++] = rightArr[j++];
            }
        }

        // Copy remaining elements of the subarrays if they exist.
        while (i < length1) {
            arr[k++] = leftArr[i++];
        }
        while (j < length2) {
            arr[k++] = rightArr[j++];
        }
    }
}