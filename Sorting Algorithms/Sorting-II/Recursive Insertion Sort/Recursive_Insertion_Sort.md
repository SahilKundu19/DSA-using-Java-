## Recursive Insertion Sort – Complete Guide

### 1. Intuition and Core Idea

Recursive Insertion Sort is the **recursive** version of Insertion Sort.

- **Intuition** (same as iterative Insertion Sort, but expressed recursively):
  - Assume the subarray from index `0` to `i-1` is **already sorted**.
  - **Insert** the element at index `i` into its correct position in that sorted part (by swapping or shifting backwards until it is in place).
  - **Recursive view**: First recursively sort the subarray from index `0` to `i-1` (so `arr[0..i-1]` is sorted). Then insert `arr[i]` into the correct position in `arr[0..i-1]` by moving it backwards with swaps until it is no longer smaller than the element to its left.
  - **Base case**: If `i == n` (no element to insert), return.

Think of it as: sort the first `i` elements recursively, then insert the next element into the sorted part.

---

### 2. Problem Statement

Given an array of `n` integers, rearrange the elements such that they are in **sorted order** (usually ascending).

- **Input**: An integer array and range `[i, n)`, e.g. `[5, 2, 4, 1, 3]`, `i = 0`, `n = 5`
- **Output**: Sorted array, e.g. `[1, 2, 3, 4, 5]`

---

### 3. Approach (Recursive Insert-One)

#### 3.1. Idea

1. **Base case**: If `i == n`, return (nothing left to insert).
2. **Recurse first**: Sort the subarray from index `0` to `i-1` (so `arr[0..i-1]` is sorted). When we return, `arr[0..i-1]` is sorted.
3. **Insert** `arr[i]` into the sorted part: swap it backwards with `arr[i-1]`, `arr[i-2]`, ... until it is in the correct position (i.e. until `arr[j-1] <= arr[j]` or we reach the start).

Your `Recursive_Insertion_Sort.java` does exactly this: `insertionSort(arr, i, n)` assumes conceptually that we are "processing" index `i`; it first inserts `arr[i]` into the sorted prefix by swapping backwards (the while loop), then recurses with `i+1`.

Wait, let me re-read the Java code:

```java
public static void insertionSort(int[] arr, int i, int n) {
    if (i == n) return;

    int j = i;
    while (j > 0 && arr[j - 1] > arr[j]) {
        int temp = arr[j - 1];
        arr[j - 1] = arr[j];
        arr[j] = temp;
        j--;
    }

    insertionSort(arr, i + 1, n);
}
```

So the order is: **first** insert `arr[i]` into the sorted part `arr[0..i-1]` (using the while loop), **then** recurse with `i+1`. So the invariant is: when we enter with index `i`, `arr[0..i-1]` is already sorted. We insert `arr[i]` into place, so when we recurse to `i+1`, `arr[0..i]` is sorted. Base case: when `i == n`, the whole array is sorted. So the doc should describe this order: at step `i`, insert `arr[i]` into the sorted prefix, then recurse for `i+1`.

#### 3.2. Algorithm (Step-by-Step)

For `insertionSort(arr, i, n)`:

1. If `i == n`, return.
2. Insert `arr[i]` into the sorted prefix `arr[0..i-1]`:
   - Set `j = i`.
   - While `j > 0` and `arr[j-1] > arr[j]`, swap `arr[j-1]` and `arr[j]`, then `j--`.
3. Recursively call `insertionSort(arr, i+1, n)`.

#### 3.3. Pseudocode

```text
insertionSort(arr, i, n):
    if i == n:
        return
    j = i
    while j > 0 and arr[j-1] > arr[j]:
        swap(arr[j-1], arr[j])
        j = j - 1
    insertionSort(arr, i + 1, n)
```

#### 3.4. Java Example (Matches Your `Recursive_Insertion_Sort.java`)

```java
public static void insertionSort(int[] arr, int i, int n) {
    if (i == n) return;

    int j = i;
    while (j > 0 && arr[j - 1] > arr[j]) {
        int temp = arr[j - 1];
        arr[j - 1] = arr[j];
        arr[j] = temp;
        j--;
    }

    insertionSort(arr, i + 1, n);
}
```

#### 3.5. Complexity

- **Time Complexity**:
  - Worst case: \(O(n^2)\)
  - Average case: \(O(n^2)\)
  - Best case (already sorted): \(O(n)\) – inner while rarely runs.
- **Space Complexity**: \(O(n)\) for the recursion stack.

---

### 4. Detailed Example with Dry Run

Sort in **ascending** order:

```text
Input: [5, 2, 4, 1, 3], i = 0, n = 5
```

#### 4.1. Call 1: insertionSort(arr, 0, 5)

- i = 0. Insert arr[0]=5 into arr[0..-1] (empty) → no swaps. Recurse insertionSort(arr, 1, 5).

#### 4.2. Call 2: insertionSort(arr, 1, 5)

- i = 1. Insert arr[1]=2 into [5]. j=1: arr[0]=5 > 2 → swap → `[2, 5, 4, 1, 3]`, j=0 → stop. Recurse insertionSort(arr, 2, 5).

#### 4.3. Call 3: insertionSort(arr, 2, 5)

- i = 2. Insert arr[2]=4 into [2, 5]. j=2: arr[1]=5 > 4 → swap → `[2, 4, 5, 1, 3]`, j=1; arr[0]=2 < 4 → stop. Recurse insertionSort(arr, 3, 5).

#### 4.4. Call 4: insertionSort(arr, 3, 5)

- i = 3. Insert arr[3]=1 into [2, 4, 5]. j=3: swap 5,1 → `[2, 4, 1, 5, 3]`; j=2: swap 4,1 → `[2, 1, 4, 5, 3]`; j=1: swap 2,1 → `[1, 2, 4, 5, 3]`; j=0 → stop. Recurse insertionSort(arr, 4, 5).

#### 4.5. Call 5: insertionSort(arr, 4, 5)

- i = 4. Insert arr[4]=3 into [1, 2, 4, 5]. j=4: swap 5,3 → `[1, 2, 4, 3, 5]`; j=3: swap 4,3 → `[1, 2, 3, 4, 5]`; j=2: 2 < 3 → stop. Recurse insertionSort(arr, 5, 5).

#### 4.6. Call 6: insertionSort(arr, 5, 5)

- i == n → return.

**Final**: `[1, 2, 3, 4, 5]`

---

### 5. Sample Inputs and Outputs

#### 5.1. Example 1

- **Input**: `[5, 2, 4, 1, 3]`
- **Output**: `[1, 2, 3, 4, 5]`

#### 5.2. Example 2

- **Input**: `[3, 1, 2]`
- **Output**: `[1, 2, 3]`

#### 5.3. Example 3 (Already Sorted)

- **Input**: `[1, 2, 3, 4]`
- **Output**: `[1, 2, 3, 4]`
- Each insertion step does at most one comparison; effectively \(O(n)\).

---

### 6. When to Use Recursive Insertion Sort

- **Good for**:
  - Learning recursive formulation of Insertion Sort.
  - Small arrays where simplicity matters.

- **Not good for**:
  - Large arrays (stack and \(O(n^2)\) time).
  - Prefer iterative Insertion Sort or faster algorithms in practice.

---

### 7. Key Takeaways for Future Revision

- **Core concept**: For index `i`, insert `arr[i]` into the sorted prefix `arr[0..i-1]` (by swapping backwards), then recurse on `i+1`.
- **Base case**: `i == n`.
- **Invariant**: When we start with index `i`, `arr[0..i-1]` is sorted; after the while loop, `arr[0..i]` is sorted.
- **Complexity**: Same as iterative Insertion Sort: worst/average \(O(n^2)\), best \(O(n)\); space \(O(n)\) for stack.

Re-read sections 3 and 4, then look at `Recursive_Insertion_Sort.java` – the code matches this explanation.

---

### For the interview

- **One-liner**: Recursively sort the first i elements, then insert the next element into the sorted prefix by swapping backwards.
- **Time**: Best O(n), average/worst O(n²). **Space**: O(n) for recursion stack (vs O(1) for iterative).
- **Stable**: Yes.
- **Common questions**: *Why use iterative Insertion Sort in practice?* (No stack overhead; O(1) space.) *What’s the base case?* (i == n: nothing left to insert.)
