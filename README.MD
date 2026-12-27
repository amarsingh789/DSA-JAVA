# Bubble Sort in Java

This project demonstrates **bubble sort**, a simple in-place algorithm that arranges numbers in ascending order.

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

## Compile and run

From the project directory (the directory containing this README), run:

```powershell
javac -d . Sorting\BasicSorting.java
java Sorting.BasicSorting
```