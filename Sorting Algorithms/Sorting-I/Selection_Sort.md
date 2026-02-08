## Selection Sort – Complete Guide

### 1. Intuition and Core Idea

Selection Sort is a simple comparison-based sorting algorithm.

- **Intuition**:  
  - Imagine you want to sort numbers in ascending order.  
  - At each step, you **select** the smallest element from the unsorted part of the array  
    and **place it at the beginning** of the unsorted part.  
  - Over time, the **sorted part grows from the left**, and the **unsorted part shrinks**.

Conceptually, you divide the array into:
- **Sorted part**: left side – already in correct order.
- **Unsorted part**: right side – still needs processing.

On each iteration:
1. Find the **minimum** element in the **unsorted** part.
2. Swap it with the **first element of the unsorted** part.

---

### 2. Problem Statement

Given an array of `n` integers, rearrange them so that they are in **sorted order** (typically ascending).

- **Input**: An integer array, e.g. `[5, 2, 4, 1, 3]`
- **Output**: Sorted array, e.g. `[1, 2, 3, 4, 5]`

---

### 3. Brute-Force Approach (Naive Selection Idea)

Here, “brute force” means we are not careful with how much of the array we scan each time.

#### 3.1. Idea

- At every position `i`, you **scan the entire array** to find the smallest element and then swap it with `arr[i]`.
- This ignores the fact that the left side is already sorted and doesn’t really need to be scanned.

#### 3.2. Algorithm (Brute Force)

For an array `arr` of length `n`:

1. For each index `i` from `0` to `n-1`:
   - Set `minIndex = i`.
   - Scan **the entire array** (from `0` to `n-1`) to find the index of the smallest element.
   - Swap `arr[i]` with `arr[minIndex]`.

This is a slightly wasteful version of Selection Sort because it:
- Re-scans already sorted positions on the left.
- Does more comparisons than necessary.

#### 3.3. Pseudocode (Brute Force)

```text
for i from 0 to n-1:
    minIndex = i
    for j from 0 to n-1:   // scans whole array every time
        if arr[j] < arr[minIndex]:
            minIndex = j
    swap(arr[i], arr[minIndex])
```

#### 3.4. Java Example (Brute Force)

```java
public static void selectionSortBrute(int[] arr) {
    int n = arr.length;

    for (int i = 0; i < n; i++) {
        int minIndex = i;

        // scans the entire array every time (including sorted part)
        for (int j = 0; j < n; j++) {
            if (arr[j] < arr[minIndex]) {
                minIndex = j;
            }
        }

        int temp = arr[i];
        arr[i] = arr[minIndex];
        arr[minIndex] = temp;
    }
}
```

#### 3.5. Complexity (Brute Force)

- **Time Complexity**:
  - Worst, average, best: \(O(n^2)\) comparisons (and with a larger constant due to extra scans).
- **Space Complexity**: \(O(1)\) (in-place).

Even though asymptotically it’s still \(O(n^2)\), it is **less efficient in practice** than the standard “optimal” version of Selection Sort because it does unnecessary comparisons.

---

### 4. Optimal Selection Sort (Standard Implementation)

The standard, more optimal approach to Selection Sort **only scans the unsorted part** of the array.

#### 4.1. Idea

For each position `i`:

1. Assume `arr[i]` is the minimum (`minIndex = i`).
2. Scan only from `i+1` to `n-1` to find the actual minimum.
3. Swap the minimum element found with `arr[i]`.

So:
- After the 1st pass, position `0` has the smallest element.
- After the 2nd pass, position `1` has the 2nd smallest, and so on.

#### 4.2. Pseudocode (Optimal Selection Sort)

```text
for i from 0 to n-2:
    minIndex = i
    for j from i+1 to n-1:
        if arr[j] < arr[minIndex]:
            minIndex = j
    swap(arr[i], arr[minIndex])
```

- Outer loop index `i`: boundary between sorted and unsorted parts.
- Inner loop index `j`: scans the **unsorted part only** to find the minimum.
- One swap per iteration of `i`.

#### 4.3. Java Code (Matches Your `Selection_Sort.java`)

```java
public static void selectionSort(int[] arr) {
    for (int i = 0; i < arr.length - 1; i++) {
        int minIndex = i;

        // find index of minimum element in the unsorted part
        for (int j = i + 1; j < arr.length; j++) {
            if (arr[j] < arr[minIndex]) {
                minIndex = j;
            }
        }

        // place the minimum at position i
        int temp = arr[i];
        arr[i] = arr[minIndex];
        arr[minIndex] = temp;
    }
}
```

#### 4.4. Complexity (Optimal Selection Sort)

- **Time Complexity**:
  - Worst case: \(O(n^2)\)
  - Average case: \(O(n^2)\)
  - Best case: \(O(n^2)\)  
    (even if the array is already sorted, we still scan the remaining unsorted part to “confirm” the minimum)
- **Space Complexity**: \(O(1)\) (in-place)
- **Swaps**: At most \(n-1\) swaps (one per outer loop), which is fewer than Bubble Sort in general.

---

### 5. Detailed Example with Dry Run

Let’s sort this array in ascending order using **optimal Selection Sort**:

```text
Input: [5, 2, 4, 1, 3]
```

Let `n = 5`.

---

#### 5.1. Initial State

- `arr = [5, 2, 4, 1, 3]`
- Sorted part: `[]`
- Unsorted part: `[5, 2, 4, 1, 3]`

---

#### 5.2. Pass 1 (i = 0)

- Goal: Put the **smallest element** at index `0`.
- Start: `minIndex = 0` (value `5`).

Inner loop (`j` from `1` to `4`):

- `j = 1`: compare `arr[1] = 2` with `arr[minIndex] = 5`
  - `2 < 5` → `minIndex = 1`
- `j = 2`: compare `arr[2] = 4` with `arr[minIndex] = 2`
  - `4 < 2`? No → `minIndex` stays `1`
- `j = 3`: compare `arr[3] = 1` with `arr[minIndex] = 2`
  - `1 < 2` → `minIndex = 3`
- `j = 4`: compare `arr[4] = 3` with `arr[minIndex] = 1`
  - `3 < 1`? No → `minIndex` stays `3`

After scanning:
- Minimum element is `1` at index `3`.
- Swap `arr[0]` and `arr[3]`.

Array becomes:

```text
[1, 2, 4, 5, 3]
```

- Sorted part: `[1]`
- Unsorted part: `[2, 4, 5, 3]`

---

#### 5.3. Pass 2 (i = 1)

- Goal: Put the **second smallest element** at index `1`.
- Start: `minIndex = 1` (value `2`).

Inner loop (`j` from `2` to `4`):

- `j = 2`: compare `arr[2] = 4` with `arr[minIndex] = 2`
  - `4 < 2`? No
- `j = 3`: compare `arr[3] = 5` with `arr[minIndex] = 2`
  - `5 < 2`? No
- `j = 4`: compare `arr[4] = 3` with `arr[minIndex] = 2`
  - `3 < 2`? No

After scanning:
- Minimum is still `2` at index `1`.
- Swap `arr[1]` with `arr[1]` (no real change).

Array remains:

```text
[1, 2, 4, 5, 3]
```

- Sorted part: `[1, 2]`
- Unsorted part: `[4, 5, 3]`

---

#### 5.4. Pass 3 (i = 2)

- Goal: Put the **third smallest element** at index `2`.
- Start: `minIndex = 2` (value `4`).

Inner loop (`j` from `3` to `4`):

- `j = 3`: compare `arr[3] = 5` with `arr[minIndex] = 4`
  - `5 < 4`? No
- `j = 4`: compare `arr[4] = 3` with `arr[minIndex] = 4`
  - `3 < 4` → `minIndex = 4`

After scanning:
- Minimum is `3` at index `4`.
- Swap `arr[2]` and `arr[4]`.

Array becomes:

```text
[1, 2, 3, 5, 4]
```

- Sorted part: `[1, 2, 3]`
- Unsorted part: `[5, 4]`

---

#### 5.5. Pass 4 (i = 3)

- Goal: Put the **fourth smallest element** at index `3`.
- Start: `minIndex = 3` (value `5`).

Inner loop (`j` from `4` to `4`): only one value

- `j = 4`: compare `arr[4] = 4` with `arr[minIndex] = 5`
  - `4 < 5` → `minIndex = 4`

After scanning:
- Minimum is `4` at index `4`.
- Swap `arr[3]` and `arr[4]`.

Array becomes:

```text
[1, 2, 3, 4, 5]
```

- Sorted part: `[1, 2, 3, 4]`
- Unsorted part: `[5]` (single element is automatically in correct position).

Algorithm ends. Final result:

```text
[1, 2, 3, 4, 5]
```

---

### 6. Sample Inputs and Outputs

#### 6.1. Example 1

- **Input**: `[5, 2, 4, 1, 3]`
- **Output**: `[1, 2, 3, 4, 5]`

#### 6.2. Example 2

- **Input**: `[3, 1, 2]`
- **Output**: `[1, 2, 3]`

#### 6.3. Example 3 (Already Sorted)

- **Input**: `[1, 2, 3, 4]`
- **Output**: `[1, 2, 3, 4]`
- Selection Sort will still:
  - For each `i`, scan the remaining elements to confirm the minimum.
  - So time is still \(O(n^2)\), even in the best case.

---

### 7. When to Use Selection Sort

- **Good for**:
  - Learning how comparison-based sorting works.
  - Very small arrays where implementation simplicity matters more than speed.
  - Situations where minimizing the **number of swaps** is important (e.g., swapping is expensive).

- **Not good for**:
  - Large arrays or performance-critical applications.
  - In practice, algorithms like **Merge Sort**, **Quick Sort**, or **Heap Sort** are preferred.

---

### 8. Comparison of Approaches

- **Brute Force Selection**:
  - Scans the **entire array** each time when searching for the minimum.
  - Still \(O(n^2)\), but with more unnecessary comparisons.

- **Optimal (Standard) Selection Sort**:
  - Scans **only the unsorted part** of the array.
  - Still \(O(n^2)\) time, but with fewer comparisons than the brute-force idea.
  - Performs at most \(n-1\) swaps.

- **Compared to Bubble Sort**:
  - Both have \(O(n^2)\) time complexity.
  - Bubble Sort may perform many swaps in each pass.
  - Selection Sort has **fewer swaps**, but cannot take advantage of an already sorted array (no \(O(n)\) best case).

---

### 9. Key Takeaways for Future Revision

- **Core concept**: At each step, **select** the minimum from the unsorted part and place it at the beginning of that part.
- **Array split**: Left side = sorted, right side = unsorted.
- **Outer loop (`i`)**: Marks the boundary between sorted and unsorted parts.
- **Inner loop (`j`)**: Finds the index of the minimum element in the unsorted part.
- **Swaps**: Exactly one swap per outer loop iteration.
- **Complexity**: Always \(O(n^2)\) time, \(O(1)\) space.

Whenever you revisit Selection Sort, re-read sections 3–5 in this file, then open `Selection_Sort.java` – the code and logic will match perfectly and be easy to follow.

---

### For the interview

- **One-liner**: At each step, select the minimum from the unsorted part and swap it to the front; sorted part grows from the left.
- **Time**: O(n²) best, average, and worst. **Space**: O(1) in-place.
- **Stable**: No (swaps can change relative order of equal elements).
- **Common questions**: *Why is there no O(n) best case?* (We always scan the unsorted part; no early exit.) *Selection vs Bubble?* (Selection does at most n−1 swaps; Bubble can do many swaps. Selection doesn’t benefit from nearly sorted input.)


