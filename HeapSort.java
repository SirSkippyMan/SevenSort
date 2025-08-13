/**
 * Heap Sort
 * @author: Josh Nygaard
 * v1.0
 */

class HeapSort {
    /**
     * heapSort()
     * Organizes the array into a heap, sorting it by comparing the
     * child nodes to the parent nodes.
     * TIME COMPLEXITY: O(n log n)
     * 
     * @param arr[] - array that is being sorted
     *
     */
    static void sort(int arr[]) {
        int n = arr.length;

        // Build the heap
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(arr, n, i);
        }

        // Extract an element from the heap one by one.
        for (int i = n - 1; i > 0; i--) {
            Utilities.swap(arr, 0, i); // Move the current root to the end
            heapify(arr, i, 0); // Reduce the heap
        }
    }

    /**
     * heapify()
     * USED BY HEAPSORT - Creates a subtree of a heap with a given node
     * (i) which is an index of the array.
     * 
     * @param arr[] - the array that is being sorted
     * @param n - the length of the subarray
     * @param i - the index of the root node
     */
    private static void heapify(int arr[], int n, int i) {
        int max = i; // Current root

        // Initialize the left and right indexes
        int left = 2 * i + 1;
        int right = left + 1;

        // Check the children - if any of them are larger than the root,
        // that child becomes the root.
        if (left < n && arr[left] > arr[max]) {
            max = left;
        }
        if (right < n && arr[right] > arr[max]) {
            max = right;
        }

        // Check if the max is not the root
        if (max != i) {
            Utilities.swap(arr, i, max); // If so, swap the child and the parent
            heapify(arr, n, max); // Recursively calls itself to create the full heap
        }
    }
}