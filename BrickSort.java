/**
 * Brick Sort
 * @author: Josh Nygaard
 * v1.0
 */

class BrickSort {
    /**
     * brickSort()
     * Also known as even-odd sort - passes through even-indexed
     * elements and swaps the next element ahead if the next one is
     * smaller. Does the same thing with odd-indexed elements, and
     * repeatedly iterates through the array until no swaps occur and the
     * entire array is sorted.
     * TIME COMPLEXITY: O(n^2)
     * 
     * @param arr[] - the array that is being sorted
     */
    static void sort(int arr[]) {
        boolean sorted = false;
        while (!sorted) {
            sorted = true; // Or so we think...
            int n = arr.length;

            // Even pass
            for (int i = 0; i <= n - 2; i += 2) {
                if (arr[i] > arr[i + 1]) {
                    Utilities.swap(arr, i, i + 1);
                    sorted = false; // Sike!
                }
            }

            // Odd pass
            for (int i = 1; i <= n - 2; i += 2) {
                if (arr[i] > arr[i + 1]) {
                    Utilities.swap(arr, i, i + 1);
                    sorted = false; // Sike!
                }
            }
        }
    }
}