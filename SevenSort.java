/**
 * ========== SevenSort ==========
 * This program features several sorting algorithms and is intended to
 * compare the efficiency of each sorting algorithm. It starts with an
 * array of 100 elements, sorts them using each algorithm, and
 * calculates the elapsed time for each algorithm to sort the array. It
 * repeats for an array of 200 elements, then for an array of 300
 * elements, all the way to 100,000 elements. The amount of time for
 * each algorithm to finish sorting the array can be found in a report
 * document titled 'report.txt'. Additionally, other helpful information
 * can be found in 'README.txt'.
 * 
 * The following sorting algorithms are used in this program:
 *     > Selection sort
 *     > Bubble sort
 *     > Insertion sort
 *     > Merge sort
 *     > Quick sort
 *     > Heap sort
 *     > Brick sort
 * 
 * WARNING: This program will take several hours to run. Do not turn off
 * your computer while running this program.
 * 
 * Credits: Some of the sorting algorithms were developed with the help
 * of resources from GeeksForGeeks. The rest of the code was written by
 * me.
 * 
 * @author: Josh Nygaard
 * v1.0
 */

// Packages
import java.io.FileWriter;
import java.io.File;
import java.io.IOException;
import java.util.Random;

class SevenSort {
    public static void main(String args[]) {
        long progStart = System.nanoTime(); // For program time calculation

        // Opening print statements
        System.out.println("==========  Welcome to SevenSort! ==========");
        System.out.println("This program measures the amount of time in milliseconds");
        System.out.println("it takes for arrays of lengths from 100 - 100,000 to be");
        System.out.println("sorted. It runs each of the following sorting algorithms");
        System.out.println("for each of the following algorithms:");
        System.out.println("    > Selection sort");
        System.out.println("    > Bubble sort");
        System.out.println("    > Insertion sort");
        System.out.println("    > Merge sort");
        System.out.println("    > Quick sort");
        System.out.println("    > Heap sort");
        System.out.println("    > Brick sort");
        System.out.println("The program increments by 100 from 100 to 100,000, meaning");
        System.out.println("that the program starts with an array of 100 elements, then");
        System.out.println("200 elements, then 300, all the way to 100,000 elements. For");
        System.out.println("each iteration, each algorithm is run on the same array, and");
        System.out.println("the amount of time in milleseconds is reported for each");
        System.out.println("algorithm per iteration, which is then recorded on a report");
        System.out.println("document that can be accessed after the program ends.\n");
        System.out.println("WARNING: This program will take several hours to run. Do not");
        System.out.println("turn off your computer.\n");

        // Create the report file
        System.out.println("Creating report file...");
        File report = new File("report.txt");

        // Main loop
        int iteration = 1;
        System.out.println("Successfully created 'report.txt'.\n");
        try (FileWriter fw = new FileWriter(report)) {
            Random rand = new Random();
            fw.write("Selection Sort\tBubble Sort\tInsertion Sort\tMerge Sort\tQuick Sort\tHeap Sort\tBrick Sort\n");
            for (int i = 100; i < 100001; i += 100) {
                // Start of iteration
                System.out.println("===== ITERATION #" + iteration + " =====");
                long iterationStart = System.nanoTime();
                
                // Initialize the array
                System.out.println("Initializing array of " + i + " elements...");
                int arr[] = new int[i];
                for (int j = 0; j < i; j++) {
                    arr[j] = rand.nextInt(100000);
                }

                // Run each of the seven algorithms on the array
                System.out.println("Running sorting algorithms on array of " + i + " elements...");
                for (int k = 0; k < 7; k++) {
                    int arrCopy[] = arr.clone();
                    long sortStart = System.nanoTime();
                    
                    if (k == 0) {
                        SelectionSort.sort(arrCopy);
                        System.out.print("\t> Selection sort completed in ");
                    } else if (k == 1) {
                        BubbleSort.sort(arrCopy);
                        System.out.print("\t> Bubble sort completed in ");
                    } else if (k == 2) {
                        InsertionSort.sort(arrCopy);
                        System.out.print("\t> Insertion sort completed in ");
                    } else if (k == 3) {
                        MergeSort.sort(arrCopy, 0, i - 1);
                        System.out.print("\t> Merge sort completed in ");
                    } else if (k == 4) {
                        QuickSort.sort(arrCopy, 0, i - 1);
                        System.out.print("\t> Quick sort completed in ");
                    } else if (k == 5) {
                        HeapSort.sort(arrCopy);
                        System.out.print("\t> Heap sort completed in ");
                    } else {
                        BrickSort.sort(arrCopy);
                        System.out.print("\t> Brick sort completed in ");
                    }
                    
                    // Calculate and record time for the algorithm to run
                    long sortTime = System.nanoTime() - sortStart;
                    System.out.println(Long.toString(sortTime) + " ns.");
                    fw.write(Long.toString(sortTime) + "\t");
                }

                // Calculate time of iteration
                fw.write("\n");
                long iterationTime = System.nanoTime() - iterationStart;
                System.out.println("===== Iteration #" + iteration + " completed in " + iterationTime + " ns. =====\n");
                iteration++;
            }
            fw.write("\nThis file was auto-generated by SomethingAmazing.java. Instructions for data display can be found in README.txt.");
        } catch (IOException e) {
            System.out.println("ERROR: Unable to create or write to report file. Please re-run the program.");
            e.printStackTrace();
        }

        // Convert total program time from ns to hh:mm:ss.xx
        long progTime = System.nanoTime() - progStart;
        long totalMillis = progTime / 1000000;
        long totalSecs = totalMillis / 1000;
        long hrs = totalSecs / 3600;
        long mins = (totalSecs % 3600) / 60;
        long secs = totalSecs % 60;
        long xx = (totalMillis % 1000) / 10;
        System.out.printf("Program completed in %d:%02d:%02d.%02d\n", hrs, mins, secs, xx);

        // Closing print statements
        System.out.println("Report file can be found as 'report.txt'. Information on how to");
        System.out.println("read and display the data can be found in 'README.txt'.");
        System.out.println("========== END OF PROGRAM ==========");
    }
}