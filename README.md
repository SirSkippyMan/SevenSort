# SevenSort
**Author:** Josh Nygaard  
> Contact: sirskippyman@gmail.com  
> [LinkedIn](https://www.linkedin.com/in/josh-nygaard/)  
**Version:** v1.0

## Introduction
Welcome to SevenSort! This is an analytical Java program that measures the efficiency of various sorting algorithms.

### How it works:
1. The program creates a jumbled array of 100 integers. This array will be sorted using the following algorithms:
    - Selection sort
    - Bubble sort
    - Insertion sort
    - Quick sort
    - Heap sort
    - Merge sort
    - Brick sort (a.k.a. even-odd sort)
2. After each sorting algorithm finishes, the amount of time to sort the array will be recorded in `report.txt`.
3. This will repeat for arrays of size 200, 300, 400, ... up to 100,000.

## The Sorting Algorithms

### 1. Selection Sort
**Concept:** Finds the smallest element in the unsorted portion and swaps it into the correct position.  
**Steps:**
1. Consider the first unsorted position as current index.
2. Find the smallest element in the unsorted portion.
3. Swap with the element at the current index.
4. Move the sorted/unsorted boundary one position right.

**Complexity:**  
- Time: O(n²) for all cases  
- Space: O(1)

### 2. Bubble Sort
**Concept:** Compares adjacent elements and swaps if out of order. Large values "bubble" to the end.  
**Steps:**
1. Compare adjacent elements.
2. Swap if in the wrong order.
3. After each pass, largest unsorted value is at the end.
4. Repeat until no swaps.

**Complexity:**  
- Best: O(n) with early exit, otherwise O(n²)  
- Average: O(n²)  
- Worst: O(n²)  
- Space: O(1)

### 3. Insertion Sort
**Concept:** Builds a sorted portion one element at a time.  
**Steps:**
1. Start with the second element.
2. Compare left until a smaller element is found or start reached.
3. Shift larger elements right, insert current item.
4. Repeat.

**Complexity:**  
- Best: O(n)  
- Average: O(n²)  
- Worst: O(n²)  
- Space: O(1)

### 4. Merge Sort
**Concept:** Divide and conquer: split, sort, merge.  
**Steps:**
1. Split until subarrays of length 1.
2. Merge sorted halves.

**Complexity:**  
- Time: O(n log n)  
- Space: O(n)

### 5. Quick Sort
**Concept:** Selects pivot, partitions array, sorts partitions recursively.  
**Steps:**
1. Choose pivot.
2. Partition into `< pivot` and `> pivot`.
3. Sort partitions.

**Complexity:**  
- Best: O(n log n)  
- Average: O(n log n)  
- Worst: O(n²)  
- Space: O(log n) average, O(n) worst

### 6. Heap Sort
**Concept:** Uses max-heap to sort.  
**Steps:**
1. Build max-heap.
2. Swap root with last element.
3. Reduce heap size, heapify.
4. Repeat.

**Complexity:**  
- Time: O(n log n)  
- Space: O(1)

### 7. Brick Sort (Even–Odd Sort)
**Concept:** Alternates between even-indexed and odd-indexed comparisons.  
**Steps:**
1. Compare even-indexed pairs.
2. Compare odd-indexed pairs.
3. Repeat until sorted.

**Complexity:**  
- Best: O(n)  
- Average: O(n²)  
- Worst: O(n²)  
- Space: O(1)

## Prerequisites
Before running this program, install:

1. **gcc** (for compiling setup)  
```bash
sudo apt install build-essential
```

2. **Java Development Kit**  
Includes `javac` and `java`.  

Debian/Ubuntu:  
```bash
sudo apt update
sudo apt install default-jdk
```

Fedora:  
```bash
sudo dnf install java-latest-openjdk java-latest-openjdk-devel
```

Arch:  
```bash
sudo pacman -S jdk-openjdk
```

Verify:  
```bash
java -version
javac -version
```

## Running the Program/Test
To run full program:  
```bash
./sevenSort
```

To run tests:  
```bash
./sevenSort test
```

## Reporting
The report is in `report.txt` with columns for each algorithm:  
1. Selection sort  
2. Bubble sort  
3. Insertion sort  
4. Merge sort  
5. Quick sort  
6. Heap sort  
7. Brick sort  

**Import into Google Sheets:**  
1. Create new spreadsheet.  
2. File > Import > Upload `report.txt`.  
3. Replace current sheet.  
4. Insert > Chart > Line chart.  
5. Add series for columns B–G.

## Warnings
1. Program takes 1–6 hours. Don't power off during run.  
2. Restarting deletes `report.txt`. Backup if needed.  
3. Don't open or edit `report.txt` while program runs.

## Credits
- Some algorithms adapted from GeeksForGeeks.  
- Remaining code written by Josh Nygaard.
