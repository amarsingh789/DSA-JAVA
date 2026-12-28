# Sorting Algorithms in Java

This project contains three Java examples that sort integer arrays in ascending order:

1. Bubble sort
2. Selection sort
3. Insertion sort

Each algorithm rearranges the given array in place, so it changes the original array rather than creating a sorted copy.

## 1. Bubble sort

**Source:** `Sorting\BasicSorting.java`

Bubble sort repeatedly compares neighboring values and swaps them when they are in the wrong order. After each pass, the largest value in the unsorted portion has moved to the end. The inner loop gets shorter on each pass because the end of the array is already sorted.

In `bubbleSort(int[] arr)`, the outer loop allows up to `arr.length - 1` passes. The inner loop compares `arr[j]` with `arr[j + 1]`; if the left value is greater, a temporary variable is used to swap them. Since the method swaps only when the left value is greater, equal values keep their relative order.

The `main` method sorts `[5, 4, 1, 3, 2]`, then calls `printArr` to display:

```text
1 2 3 4 5
```

## 2. Selection sort

**Source:** `Sorting\SelectionSorting.java`

Selection sort divides the array into a sorted section at the beginning and an unsorted section after it. On each pass, it finds the smallest value in the unsorted section and swaps it into the first unsorted position.

In `selectionSort(int[] arr)`, the outer loop variable `i` marks the first unsorted position. `minPos` stores the index of the smallest value found so far. The inner loop checks the rest of the array, including its last element, then the method swaps `arr[minPos]` with `arr[i]`.

The `main` method sorts `[5, 4, 1, 3, 2]` and prints:

```text
1 2 3 4 5
```

## 3. Insertion sort

**Source:** `Sorting\InsertionSorting.java`

Insertion sort builds a sorted section from left to right. For each new value, it shifts larger values in the sorted section one position to the right, then inserts the new value into the open position.

In `insertionSort(int[] arr)`, `curr` saves the value being inserted and `prev` starts at the index before it. The `while` loop shifts values while they are greater than `curr`. When the correct position is found, the method puts `curr` at `arr[prev + 1]`. Because it shifts only values greater than `curr`, equal values keep their relative order.

The `main` method sorts `[5, 1, 3, 2, 4]` and prints:

```text
1 2 3 4 5
```

## Shared methods

Each class has a `printArr(int[] arr)` method. It prints each array value followed by a space, then prints a newline. Each `main` method creates its own sample array, calls its sorting method, and prints the result.

## Complexity comparison

| Algorithm | Best time | Average time | Worst time | Extra space | Stable |
|---|---:|---:|---:|---:|---|
| Bubble sort | O(n²) | O(n²) | O(n²) | O(1) | Yes |
| Selection sort | O(n²) | O(n²) | O(n²) | O(1) | No |
| Insertion sort | O(n) | O(n²) | O(n²) | O(1) | Yes |

Here, *n* is the number of array elements. This bubble sort implementation does not stop early when a pass makes no swaps, so its best-case time is also O(n²). Insertion sort's best case occurs when the array is already sorted.

## Compile and run

From the project directory (the directory containing this README), compile all three classes:

```powershell
javac -d . Sorting\BasicSorting.java Sorting\SelectionSorting.java Sorting\InsertionSorting.java
```

Run an algorithm by launching its class:

```powershell
java Sorting.BasicSorting
java Sorting.SelectionSorting
java Sorting.InsertionSorting
```
