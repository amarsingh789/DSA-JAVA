# Sorting Algorithms in Java

This project demonstrates **bubble sort** and **selection sort**, two in-place algorithms for arranging numbers in ascending order.

## What the program does

`Sorting\BasicSorting.java` starts with the array:

```text
[5, 4, 1, 3, 2]
```

It sorts the array and prints:

```text
1 2 3 4 5
```

## How the code works

- `bubbleSort(int[] arr)` makes repeated passes through the array. It compares each pair of neighboring elements and swaps them when the left value is greater than the right value. After each pass, the largest value not yet in its final position has moved to the end.
- The outer loop runs at most `arr.length - 1` passes. The inner loop gets shorter each pass because the values at the end are already sorted.
- `printArr(int[] arr)` prints each element followed by a space, then starts a new line.
- `main` creates the sample array, calls `bubbleSort`, and then calls `printArr` to display the sorted result.

The sort changes the original array directly. Because it swaps only when the left value is greater, equal values are not swapped with each other.

## Complexity

- **Time:** O(n²) in the average and worst cases, where *n* is the number of elements. This implementation does not stop early if a pass makes no swaps.
- **Extra space:** O(1), because sorting is done in the original array using only a temporary variable for swaps.

## Selection sort

Selection sort divides the array into a sorted section at the beginning and an unsorted section after it. On each pass, it finds the smallest value in the unsorted section and swaps that value into the first unsorted position.

### How `SelectionSorting.java` works

- `selectionSort(int[] arr)` uses the outer loop variable `i` as the first position in the unsorted section.
- `minPos` stores the index of the smallest value found so far. The inner loop compares later values with `arr[minPos]`.
- After the search, the code swaps `arr[minPos]` with `arr[i]`.
- `printArr(int[] arr)` prints the elements separated by spaces, and `main` creates the sample array, sorts it, and prints it.

### Boundary issue in the current code

The inner loop currently uses `j < arr.length - 1`. This skips the last array element when searching for the minimum. With the sample input `[5, 4, 1, 3, 2]`, the current code prints:

```text
1 3 4 5 2
```

To include the last element and fully sort the array, change the inner loop condition to `j < arr.length`. With that correction, the output is:

```text
1 2 3 4 5
```

### Complexity

- **Time:** O(n²) in the best, average, and worst cases, because the code searches the remaining unsorted portion on each pass.
- **Extra space:** O(1), because the sort rearranges the original array and uses only a temporary variable for swapping.

## Compile and run

From the project directory (the directory containing this README), run:

```powershell
javac -d . Sorting\BasicSorting.java Sorting\SelectionSorting.java
java Sorting.BasicSorting
java Sorting.SelectionSorting
```