/**
 * SevenSort - Setup
 * This file sets up the SevenSort 
 * program by running all necessary 
 * commands to compile the programs. It 
 * can also run the test program (if
 * specified).
 * 
 * Run the program:
 *     ./sevenSort
 * 
 * Run the test cases:
 *     ./sevenSort test
 *
 * @author: Josh Nygaard
 * v1.0
 */

// Packages
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <sys/time.h>

/**
 * systemExec
 * This function handles the execution of the compilation/run commands.
 * It prints debug messages and handles any errors that may come up when
 * executing the commands.
 * 
 * @param cmd - The command that needs to be executed.
 * @param msg - The debug message that gets printed.
 * @param lvl - The level of indentation.
 */
void systemExec(char* cmd, char* msg, int lvl) {
    // lvl cannot be negative.
    if (lvl < 0) {
        lvl = 0;
    }

    // Indents the debug messages based on the provided lvl parameter.
    for (int i = 0; i < lvl - 1; i++) {
        printf("    ");
    }
    printf("%s\n", msg); // Prints the debug message.

    // Error handling
    if (system(cmd) != 0) {
        fprintf(stderr, "ERROR: A problem occurred compiling the project. Please try again.\n");
        exit(1);
    }
}

/**
 * main()
 * This function executes the setup commands. It also calculates the
 * amount of time it takes to do so for debugging purposes.
 * 
 * @param argv[1] - "test" if it is the 
 * test program (runs the entire program 
 * if empty).
 */
int main(int argc, char** argv) {
    // Start counting setup runtime (not needed here)
    //struct timeval start;
    //gettimeofday(&start, NULL);

    printf("Getting things ready...\n");

    systemExec("rm -f *.class", "> Updating class files...", 2);

    // Compile all files (except Testing.java)
    printf("    > Compiling sorting algorithms...\n");
    systemExec("javac SelectionSort.java", "> Compiling Selection Sort...", 3);
    systemExec("javac InsertionSort.java", "> Compiling Insertion Sort...", 3);
    systemExec("javac BubbleSort.java", "> Compiling Bubble Sort...", 3);
    systemExec("javac QuickSort.java", "> Compiling Quick Sort...", 3);
    systemExec("javac MergeSort.java", "> Compiling Merge Sort...", 3);
    systemExec("javac HeapSort.java", "> Compiling Heap Sort...", 3);
    systemExec("javac BrickSort.java", "> Compiling Brick Sort...", 3);
    systemExec("javac Utilities.java", "> Compiling Utilities...", 2);

    // Either runs the tests or the program 
    // (specified by the command line arguments)
    if (argc > 1) {
        if (strcmp(argv[1], "test") == 0) {
            systemExec("javac -cp .:/usr/share/java/junit4.jar *.java", "> Compiling test program...", 2);
            systemExec("java -cp .:/usr/share/java/junit4.jar org.junit.runner.JUnitCore Testing", "> Running test program...", 2);
        }
    } else {
        systemExec("javac SevenSort.java", "> Compiling main program...", 2);
        systemExec("java SevenSort", "> Running main program...", 2);
    }
    
    // Calculate runtime (not needed here)
    //struct timeval end;
    //gettimeofday(&end, NULL);
    //double runtime = (end.tv_sec - start.tv_sec) + (end.tv_usec - start.tv_usec) / 1e6;
    //printf("Compilation OK, Runtime: %.2fs\n", runtime);

    return 0;
}
