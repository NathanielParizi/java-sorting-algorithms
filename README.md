# Sorting algorithms in Java

Eight implementations sort an integer array in ascending order and write the result into the supplied array. The table compares worst-case time and auxiliary space for n elements.

| Algorithm | How it works | Worst-case time | Extra space |
| --- | --- | --- | --- |
| Bubble | Swap adjacent out-of-order values. Stop after a pass with no swaps. | O(n²) | O(1) |
| Selection | Find the smallest remaining value and swap it into the next slot. | O(n²) | O(1) |
| Insertion | Shift larger values right to insert each value into a sorted prefix. | O(n²) | O(1) |
| Merge | Sort two halves recursively and merge them using a shared buffer. | O(n log n) | O(n) |
| Quick | Partition around a random pivot into smaller, equal, and larger values. | O(n²) | O(log n) |
| Heap | Build a max-heap and repeatedly move its largest value to the end. | O(n log n) | O(1) |
| Counting | Count occurrences in each integer bucket and write the values back in order. | O(n + r) | O(r) |
| Radix | Distribute values by one byte at a time, preserving order within each bucket. | O(d(n + b)) | O(n + b) |

Bubble and insertion take O(n) time on already sorted input. Selection still scans the remaining suffix on every pass. Randomized quicksort takes O(n log n) expected time and recurses only on the smaller partition.

Counting sort works well when the range r = max − min + 1 is small. Pass a positive bucket budget to countingSort. If the required range exceeds it, the method throws IllegalArgumentException before modifying the array.

Radix sort uses d = 4 passes and b = 256 buckets for Java int values, giving O(n) time for this fixed-width type. Flipping the sign bit for digit extraction puts negative numbers before nonnegative ones.

## Run

```sh
javac Sorts.java
java Sorts
```

The bubble sort example prints `[-2, 0, 4, 4, 5]`. The other methods are callable directly, for example `Sorts.mergeSort(values)` or `Sorts.countingSort(values, 256)`.
