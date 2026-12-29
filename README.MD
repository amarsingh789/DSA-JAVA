# Sorting Algorithms in Java

This project contains Java examples that demonstrate five sorting approaches:

1. Bubble sort
2. Selection sort
3. Insertion sort
4. Java's built-in `Arrays.sort`
5. Counting sort

The sorting examples rearrange the given array, so they change the original array rather than returning a sorted copy. Some methods use an auxiliary array while sorting.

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

## 4. Java built-in sorting

**Source:** `Sorting\InBuildSort.java`

Java provides the `Arrays.sort` methods so you can sort arrays without writing the sorting algorithm yourself. This example uses an `Integer[]` (object array) and calls:

```java
Arrays.sort(arr, 0, 3, Collections.reverseOrder());
```

The `fromIndex` is inclusive and the `toIndex` is exclusive, so this call sorts only indexes `0`, `1`, and `2` in descending order. Elements from index `3` onward remain unchanged. The starting array is `[5, 4, 1, 3, 2]`; its first three values are already in descending order, so the program prints:

```text
5 4 1 3 2
```

To sort the entire array in ascending order, use `Arrays.sort(arr)`. To sort the entire array in descending order, use `Arrays.sort(arr, Collections.reverseOrder())`. The reverse-order overload requires an object array such as `Integer[]`, not a primitive `int[]`.

`InBuildSort.java` also defines a custom method named `InBuildSort(Integer[] arr)`. That method implements selection sort, but its call in `main` is commented out, so the current program uses Java's built-in sort instead.

## 5. Counting sort

**Source:** `Sorting\CountingSorting.java`

Counting sort sorts nonnegative integer values by counting how many times each value appears. Instead of comparing pairs of array elements, it builds a frequency array, then writes each value back into the original array in ascending order according to its frequency.

In `CountingSort(int[] arr)`, the first loop finds the largest value. The method creates `count`, where each index represents a value and each entry stores that value's frequency. The final loop walks through `count` from smallest to largest and writes each value into `arr` as many times as it appeared. `printArr(int[] arr)` displays the result.

The sample in `main` starts with `[5, 4, 1, 7, 1, 6, 5, 2, 3, 2]` and prints:

```text
1 1 2 2 3 4 5 5 6 7
```

This implementation requires a **nonempty array of nonnegative integers**. Negative values cannot be used as indexes in `count`, and an empty array would not produce a valid count-array size.

## Shared methods

The sorting classes have a `printArr` method that prints each array value followed by a space, then prints a newline. Each `main` method creates a sample array and displays its result.

## Complexity comparison

| Algorithm | Best time | Average time | Worst time | Extra space | Stable |
|---|---:|---:|---:|---:|---|
| Bubble sort | O(n²) | O(n²) | O(n²) | O(1) | Yes |
| Selection sort | O(n²) | O(n²) | O(n²) | O(1) | No |
| Insertion sort | O(n) | O(n²) | O(n²) | O(1) | Yes |
| `Arrays.sort` on object arrays | O(n) | O(n log n) | O(n log n) | O(n) | Yes |
| Counting sort | O(n + k) | O(n + k) | O(n + k) | O(k) | N/A* |

Here, *n* is the number of elements being sorted and *k* is the range of values counted (from zero through the largest value in this implementation). The `Arrays.sort` row refers to Java's stable object-array sort; its actual temporary-space use can vary with the input. This bubble sort implementation does not stop early when a pass makes no swaps, so its best-case time is also O(n²). Insertion sort's best case occurs when the array is already sorted. *Stability is not applicable to this integer-only counting-sort example; this implementation rewrites values and does not preserve the order of associated records.

## Compile and run

From the project directory (the directory containing this README), compile the examples:

```powershell
javac -d . Sorting\BasicSorting.java Sorting\SelectionSorting.java Sorting\InsertionSorting.java Sorting\InBuildSort.java Sorting\CountingSorting.java
```

Run an algorithm by launching its class:

```powershell
java Sorting.BasicSorting
java Sorting.SelectionSorting
java Sorting.InsertionSorting
java InBuildSort
java CountingSorting
```
