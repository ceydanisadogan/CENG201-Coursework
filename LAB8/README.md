# Lab 8 – Sorting Algorithms

## Exercise 1 – Chocolate Distribution (Merge Sort)

- `ChocolateDistribution.java` implements Merge Sort and checks each consecutive group of `m` packets.
- Merge Sort: **O(n log n)**.
- Checking consecutive groups: **O(n)**, because there are `n - m + 1` groups and each difference is calculated in constant time.
- Overall time complexity: **O(n log n)**.

### Why is Merge Sort O(n log n)?
The array is divided into halves for about `log n` levels. At each level, merging processes all `n` elements, so the total is `O(n log n)`.

### Why is examining the groups O(n)?
There are `n - m + 1` consecutive groups. Each group needs one subtraction and comparison, both constant-time operations. Therefore, the scan is `O(n)`.

## Exercise 2 – Kth Smallest and Kth Largest (Quickselect)

- `QuickSelectKSmallLarge.java` implements partition and iterative Quickselect.
- Average time complexity: **O(n)** per selection.
- Worst-case time complexity: **O(n²)** per selection.
- The program uses separate array copies because Quickselect rearranges the array.

Both programs use only the algorithms requested in the assignment; the array is not sorted with `Arrays.sort()`.
