## Recursive Bubble Sort – Complete Guide

### 1. Intuition and Core Idea

Recursive Bubble Sort is the **recursive** version of Bubble Sort.

- **Intuition**:
  - Same idea as iterative Bubble Sort: repeatedly compare adjacent elements and swap if they are in the wrong order so that the **largest** element in the unsorted part "bubbles up" to the end.
  - **Recursive view**: Do **one full pass** over the array (compare and swap adjacent pairs). After that pass, the largest element is at the last position. Then **recursively** sort the remaining `n-1` elements.
  - **Base case**: If `n == 1`, the single element is already sorted; return.

Think of it as: one pass to fix the last position, then recurse on the rest.

---

### 2. Problem Statement

Given an array of `n` integers, rearrange the elements such that they are in **sorted order** (usually ascending).

- **Input**: An integer array and its length (or range), e.g. `[5, 1, 4, 2]`, `n = 4`
- **Output**: Sorted array, e.g. `[1, 2, 4, 5]`

---

### 3. Approach (Recursive One-Pass)

#### 3.1. Idea

1. **Base case**: If `n == 1`, return (single element is sorted).
2. **One pass**: For `j` from `0` to `n-2`, compare `arr[j]` and `arr[j+1]`; swap if `arr[j] > arr[j+1]`. After this pass, the largest element in the first `n` elements is at index `n-1`.
3. **Optimization (optional)**: Use a flag `didswap`. If no swap occurred in the pass, the array is already sorted; return.
4. **Recurse**: Call the same function on the same array but with size `n-1` (so we only "sort" the first `n-1` elements conceptually; the last one is already fixed).

This matches your `Recursive_Bubble_Sort.java`: you pass `arr` and `n`, do one pass over indices `0` to `n-2`, then call `bubbleSort(arr, n-1)`.

#### 3.2. Algorithm (Step-by-Step)

For an array `arr` and length `n` (we consider indices `0` to `n-1`):

1. If `n == 1`, return.
2. Set `didswap = false`.
3. For `j` from `0` to `n-2`:
   - If `arr[j] > arr[j+1]`, swap them and set `didswap = true`.
4. If `didswap == false`, return (already sorted).
5. Recursively call bubble sort on `arr` with size `n-1`.

#### 3.3. Pseudocode

```text
bubbleSort(arr, n):
    if n == 1:
        return
    didswap = false
    for j from 0 to n-2:
        if arr[j] > arr[j+1]:
            swap(arr[j], arr[j+1])
            didswap = true
    if didswap == false:
        return
    bubbleSort(arr, n-1)
```

#### 3.4. Java Example (Matches Your `Recursive_Bubble_Sort.java`)

```java
public static void bubbleSort(int[] arr, int n) {
    if (n == 1) return;

    boolean didswap = false;

    for (int j = 0; j <= n - 2; j++) {
        if (arr[j] > arr[j + 1]) {
            int temp = arr[j];
            arr[j] = arr[j + 1];
            arr[j + 1] = temp;
            didswap = true;
        }
    }

    if (!didswap) return;

    bubbleSort(arr, n - 1);
}
```

#### 3.5. Complexity

- **Time Complexity**:
  - Worst case: \(O(n^2)\) (same as iterative Bubble Sort).
  - Average case: \(O(n^2)\).
  - Best case (already sorted): \(O(n)\) with early exit when no swap in first pass.
- **Space Complexity**: \(O(n)\) for the recursion stack (up to `n` levels).

---

### 4. Detailed Example with Dry Run

Sort in **ascending** order:

```text
Input: [5, 1, 4, 2], n = 4
```

#### 4.1. Call 1: bubbleSort(arr, 4)

- n = 4, not 1 → do one pass.
- j = 0: 5 > 1 → swap → `[1, 5, 4, 2]`, didswap = true.
- j = 1: 5 > 4 → swap → `[1, 4, 5, 2]`.
- j = 2: 5 > 2 → swap → `[1, 4, 2, 5]`.
- didswap = true → recurse: bubbleSort(arr, 3).

#### 4.2. Call 2: bubbleSort(arr, 3)

- One pass over indices 0..1.
- j = 0: 1 < 4 → no swap.
- j = 1: 4 > 2 → swap → `[1, 2, 4, 5]`, didswap = true.
- Recurse: bubbleSort(arr, 2).

#### 4.3. Call 3: bubbleSort(arr, 2)

- j = 0: 1 < 2 → no swap. didswap = false → return.

**Final**: `[1, 2, 4, 5]`

---

### 5. Sample Inputs and Outputs

#### 5.1. Example 1

- **Input**: `[5, 1, 4, 2, 8]`, n = 5
- **Output**: `[1, 2, 4, 5, 8]`

#### 5.2. Example 2

- **Input**: `[3, 2, 1]`, n = 3
- **Output**: `[1, 2, 3]`

#### 5.3. Example 3 (Already Sorted)

- **Input**: `[1, 2, 3, 4]`, n = 4
- **Output**: `[1, 2, 3, 4]`
- First pass: no swaps → didswap = false → return after one pass (best case \(O(n)\)).

---

### 6. When to Use Recursive Bubble Sort

- **Good for**:
  - Understanding recursion in sorting.
  - Teaching the equivalence of iterative and recursive Bubble Sort.

- **Not good for**:
  - Large arrays (stack depth and \(O(n^2)\) time).
  - Prefer iterative Bubble Sort or better algorithms (Merge Sort, Quick Sort) in practice.

---

### 7. Key Takeaways for Future Revision

- **Core concept**: One full pass to bubble the largest to the end; then recurse on size `n-1`.
- **Base case**: `n == 1`.
- **Optimization**: If no swap in a pass, return (already sorted).
- **Complexity**: Same as iterative Bubble Sort: worst/average \(O(n^2)\), best \(O(n)\); space \(O(n)\) for stack.

Re-read sections 3 and 4, then look at `Recursive_Bubble_Sort.java` – the code matches this logic.

---

### For the interview

- **One-liner**: One pass to bubble the largest to the end; then recursively sort the first n−1 elements.
- **Time**: Best O(n), average/worst O(n²). **Space**: O(n) for recursion stack (vs O(1) for iterative).
- **Stable**: Yes.
- **Common questions**: *Why prefer iterative Bubble Sort?* (Avoids stack overflow and O(n) space.) *When might you mention recursive version?* (To show recursion understanding or as a bridge to divide-and-conquer.)
