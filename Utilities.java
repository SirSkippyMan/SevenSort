/**
 * Utilities
 * Contains universal utilities used by all sorting algorithms (swap).
 * @author: Josh Nygaard
 * v1.0
 */

class Utilities {
    /**
     * swap()
     * USED BY ALL SORTING ALGORITHMS - swaps two elements in an array.
     * 
     * @param arr[] - the array that has the two elements to be swapped
     * @param a - the index of the first element
     * @param b - the index of the second element
     */
    static void swap(int arr[], int a, int b) {
        int tmp = arr[a];
        arr[a] = arr[b];
        arr[b] = tmp;
    }
}