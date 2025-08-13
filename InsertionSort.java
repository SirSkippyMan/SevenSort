/**
 * Insertion sort
 * @author: Josh Nygaard
 * v1.0
 */

class InsertionSort {
    /**
     * insertionSort()
     * Iterates through the array; if an element that is smaller than
     * previous elements is found later in the array, it moves it back
     * until the element before it is smaller.
     * TIME COMPLEXITY: O(n^2)
     * 
     * @param arr[] - the array that is being sorted
     */
    static void sort(int arr[]) {
        int n = arr.length;
        for (int i = 1; i < n; i++) {
            int max = arr[i];
            int j = i - 1;

            // Moves the smallest found element back until it's greater
            // than the initial maximum.
            while (j >= 0 && arr[j] > max) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = max;
        }
    }
}