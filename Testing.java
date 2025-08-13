/**
 * SevenSort - Testing
 * This class tests the sorting algorithms implemented to make sure that
 * they are working as they should. 
 * 
 * NOTE: I already tested them when I released this project, but decided
 * to keep this class regardless.
 * 
 * Compile and run command:
 *      ./sevenSort test
 * 
 * @author: Josh Nygaard
 * v1.0
 */

import org.junit.Test;
import static org.junit.Assert.assertArrayEquals;

public class Testing {
    // All sorting algorithms will be tested using the array below.
    int input[] = {47, 85, 23, 91, 10, 37, 58, 74, 14, 99, 67, 45, 33, 82, 26, 49, 73, 92, 1, 55, 62, 31, 39, 16, 87, 3, 21, 96, 68, 12, 34, 77, 81, 6, 42, 50, 25, 79, 56, 98, 9, 70, 36, 18, 94, 53, 28, 66, 89, 19, 80, 30, 8, 63, 22, 41, 7, 11, 64, 17, 51, 35, 86, 71, 20, 46, 5, 57, 100, 97, 44, 15, 32, 40, 61, 24, 83, 76, 2, 59, 29, 38, 90, 75, 4, 48, 13, 27, 93, 54, 78, 88, 60, 69, 52, 43, 84, 72, 65, 95};
    int output[] = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 92, 93, 94, 95, 96, 97, 98, 99, 100};

    @Test
    public void testSelectionSort() {
        // Copy the test and expected arrays to the test case.
        int arr[] = input.clone();
        int expected[] = output.clone();

        SelectionSort.sort(arr); // Run the sorting algorithm on the test array
        
        // (For debugging) Print the result of the sorting algorithm
        // System.out.print("Selection sort: ");
        // for (int i = 0; i < arr.length; i++) {
        //     System.out.print(arr[i] + " ");
        // }
        // System.out.println();

        assertArrayEquals(expected, arr); // Check if the result and expected result are the same.
    }

    @Test
    public void testBubbleSort() {
        int arr[] = input.clone();
        int expected[] = output.clone();

        BubbleSort.sort(arr);

        // System.out.print("Bubble sort: ");
        // for (int i = 0; i < arr.length; i++) {
        //     System.out.print(arr[i] + " ");
        // }
        // System.out.println();

        assertArrayEquals(expected, arr);
    }

    @Test
    public void testInsertionSort() {
        int arr[] = input.clone();
        int expected[] = output.clone();

        InsertionSort.sort(arr);

        // System.out.print("Insertion sort: ");
        // for (int i = 0; i < arr.length; i++) {
        //     System.out.print(arr[i] + " ");
        // }
        // System.out.println();

        assertArrayEquals(expected, arr);
    }

    @Test
    public void testQuickSort() {
        int arr[] = input.clone();
        int expected[] = output.clone();

        QuickSort.sort(arr, 0, arr.length - 1);

        // System.out.print("Quick sort: ");
        // for (int i = 0; i < arr.length; i++) {
        //     System.out.print(arr[i] + " ");
        // }
        // System.out.println();

        assertArrayEquals(expected, arr);
    }

    @Test
    public void testHeapSort() {
        int arr[] = input.clone();
        int expected[] = output.clone();

        HeapSort.sort(arr);

        // System.out.print("Heap sort: ");
        // for (int i = 0; i < arr.length; i++) {
        //     System.out.print(arr[i] + " ");
        // }
        // System.out.println();

        assertArrayEquals(expected, arr);
    }

    @Test
    public void testMergeSort() {
        int arr[] = input.clone();
        int expected[] = output.clone();

        MergeSort.sort(arr, 0, arr.length - 1);

        // System.out.print("Merge sort: ");
        // for (int i = 0; i < arr.length; i++) {
        //     System.out.print(arr[i] + " ");
        // }
        // System.out.println();

        assertArrayEquals(expected, arr);
    }

    @Test
    public void testBrickSort() {
        int arr[] = input.clone();
        int expected[] = output.clone();

        BrickSort.sort(arr);

        // System.out.print("Brick sort: ");
        // for (int i = 0; i < arr.length; i++) {
        //     System.out.print(arr[i] + " ");
        // }
        // System.out.println();

        assertArrayEquals(expected, arr);
    }
}

/* (For reference)
 *      Compile command: javac -cp .:/usr/share/java/junit4.jar *.java
 *      Run command: java -cp .:/usr/share/java/junit4.jar org.junit.runner.JUnitCore Testing
 */