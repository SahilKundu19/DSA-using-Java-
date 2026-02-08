# Common Complexity Classes — With Examples

A **highly detailed** reference for the most common time and space complexity classes: definition, intuition, and **code examples** in Java. Use for notes, revision, and interview prep.

---

## 1. \( O(1) \) — Constant

### 1.1 Meaning

- Number of operations (or extra space) **does not depend** on input size \( n \).
- Same cost whether \( n = 10 \) or \( n = 10^6 \).

### 1.2 Time: Examples

- **Array index access**: `arr[i]` — one step regardless of array length.
- **Hash table lookup**: Average \( O(1) \) for get/put (with good hash function and load factor).
- **Arithmetic**: `a + b`, `a * b` (for fixed-size integers).
- **Accessing head/tail of a doubly linked list** (if you hold references).

### 1.3 Space: Examples

- **In-place sort**: Only a few variables (e.g. `i`, `j`, `temp`) → \( O(1) \) extra space.
- **Single loop** with no extra arrays: \( O(1) \) extra space.

### 1.4 Code Example (Time \( O(1) \))

```java
// Get element at index i — O(1) time
int get(int[] arr, int i) {
    return arr[i];
}

// Push to stack (amortized O(1)), pop O(1)
// HashMap get/put average O(1)
```

---

## 2. \( O(\log n) \) — Logarithmic

### 2.1 Meaning

- Grows very slowly; doubling \( n \) adds only a **constant** number of steps.
- Base of log doesn't matter in Big-O (log_a n = log_b n / log_b a).

### 2.2 Time: Examples

- **Binary search** (sorted array): Each step halves the search space → \( O(\log n) \) comparisons.
- **Balanced BST**: Search, insert, delete (average) \( O(\log n) \).
- **Binary heap**: Insert, extract-min \( O(\log n) \).
- **Loop with doubling**: `for (i = 1; i <= n; i *= 2)` → \( O(\log n) \) iterations.

### 2.3 Space: Examples

- **Recursion depth** of binary search: \( O(\log n) \) stack frames.
- **Balanced tree recursion**: Depth \( O(\log n) \).

### 2.4 Code Example (Time \( O(\log n) \))

```java
// Binary search — O(log n) time, O(1) space iterative; O(log n) space recursive
int binarySearch(int[] arr, int target) {
    int left = 0, right = arr.length - 1;
    while (left <= right) {
        int mid = left + (right - left) / 2;
        if (arr[mid] == target) return mid;
        if (arr[mid] < target) left = mid + 1;
        else right = mid - 1;
    }
    return -1;
}
```

---

## 3. \( O(n) \) — Linear

### 3.1 Meaning

- Proportional to input size \( n \). Double \( n \) → roughly double the work (or space).

### 3.2 Time: Examples

- **Single loop** over \( n \) elements: linear search, one pass to find max, sum, copy.
- **Traversing a linked list** of \( n \) nodes.
- **In-order traversal** of a BST (visiting \( n \) nodes).
- **Counting sort** (when range of values is \( O(n) \)).

### 3.3 Space: Examples

- **One extra array** of size \( n \) (e.g. merge sort temp array).
- **Recursion** with linear depth (e.g. factorial, single-branch recursion over \( n \)).

### 3.4 Code Example (Time \( O(n) \))

```java
// Linear search — O(n) time, O(1) space
int linearSearch(int[] arr, int target) {
    for (int i = 0; i < arr.length; i++) {
        if (arr[i] == target) return i;
    }
    return -1;
}

// Find max — O(n) time, O(1) space
int findMax(int[] arr) {
    int max = arr[0];
    for (int x : arr) if (x > max) max = x;
    return max;
}
```

---

## 4. \( O(n \log n) \) — Linearithmic

### 4.1 Meaning

- Grows like \( n \) times \( \log n \). Faster than \( O(n^2) \), slower than \( O(n) \).
- **Optimal** for comparison-based sorting (lower bound \( \Omega(n \log n) \)).

### 4.2 Time: Examples

- **Merge sort**, **heap sort**, **quick sort** (average): \( O(n \log n) \).
- **Efficient comparison-based sorts** in general.
- **Building a heap** from \( n \) elements: \( O(n) \) (not \( n \log n \)); heap sort overall is \( O(n \log n) \) because of \( n \) extract-min operations.

### 4.3 Space: Examples

- **Merge sort**: \( O(n) \) for temp array; recursion stack \( O(\log n) \) → total auxiliary \( O(n) \).
- **Quick sort**: \( O(\log n) \) to \( O(n) \) stack (average \( O(\log n) \)).

### 4.4 Code Example (Time \( O(n \log n) \))

```java
// Merge sort — O(n log n) time, O(n) space
void mergeSort(int[] arr, int low, int high) {
    if (low >= high) return;
    int mid = low + (high - low) / 2;
    mergeSort(arr, low, mid);
    mergeSort(arr, mid + 1, high);
    merge(arr, low, mid, high);  // O(n) merge
}
// T(n) = 2T(n/2) + O(n) => T(n) = O(n log n)
```

---

## 5. \( O(n^2) \) — Quadratic

### 5.1 Meaning

- Grows like \( n^2 \). Double \( n \) → about **four times** the work. Often from **two nested loops** over \( n \).

### 5.2 Time: Examples

- **Bubble sort**, **selection sort**, **insertion sort** (worst/average).
- **Two nested loops** over same array (e.g. all pairs, duplicate check with two loops).
- **Adjacency matrix** graph traversal (visiting all \( V^2 \) entries in worst case).

### 5.3 Space: Examples

- **In-place** versions of above: \( O(1) \).
- **Matrix** of size \( n \times n \): \( O(n^2) \) if we count it as extra.

### 5.4 Code Example (Time \( O(n^2) \))

```java
// Bubble sort — O(n^2) time, O(1) space
void bubbleSort(int[] arr) {
    int n = arr.length;
    for (int i = 0; i < n - 1; i++) {
        for (int j = 0; j < n - 1 - i; j++) {
            if (arr[j] > arr[j + 1]) {
                int t = arr[j]; arr[j] = arr[j + 1]; arr[j + 1] = t;
            }
        }
    }
}

// Find all pairs — O(n^2) time
void allPairs(int[] arr) {
    for (int i = 0; i < arr.length; i++)
        for (int j = i + 1; j < arr.length; j++)
            process(arr[i], arr[j]);
}
```

---

## 6. \( O(n^3) \) — Cubic

### 6.1 Meaning

- Three nested loops over \( n \); or algorithms that do \( O(n^2) \) work per of \( n \) iterations.

### 6.2 Time: Examples

- **Naive matrix multiplication** (two \( n \times n \) matrices): three nested loops → \( O(n^3) \).
- **Floyd–Warshall** (all-pairs shortest paths): three nested loops over vertices → \( O(V^3) \).

### 6.3 Code Example

```java
// Naive matrix multiply — O(n^3) for n×n matrices
void multiply(int[][] A, int[][] B, int[][] C, int n) {
    for (int i = 0; i < n; i++)
        for (int j = 0; j < n; j++) {
            C[i][j] = 0;
            for (int k = 0; k < n; k++)
                C[i][j] += A[i][k] * B[k][j];
        }
}
```

---

## 7. \( O(2^n) \) — Exponential

### 7.1 Meaning

- Grows very fast; doubling \( n \) roughly **squares** the work. Usually from **recursive branching** without enough pruning (e.g. naive Fibonacci, subset generation).

### 7.2 Time: Examples

- **Naive recursive Fibonacci**: \( T(n) = T(n-1) + T(n-2) + O(1) \) → \( O(2^n) \) or \( O(\phi^n) \).
- **Generating all subsets** of \( n \) elements: \( 2^n \) subsets.
- **Brute-force** for some NP-hard problems.

### 7.3 Space: Examples

- **Recursion stack** for naive Fibonacci: \( O(n) \) (depth of one path).
- **Storing all subsets**: \( O(2^n \cdot n) \) if we store each subset.

### 7.4 Code Example (Time \( O(2^n) \))

```java
// Naive Fibonacci — O(2^n) time, O(n) stack space
int fib(int n) {
    if (n <= 1) return n;
    return fib(n - 1) + fib(n - 2);
}

// Generate all subsets — O(2^n) time
void subsets(int[] arr, int i, List<Integer> path, List<List<Integer>> result) {
    if (i == arr.length) {
        result.add(new ArrayList<>(path));
        return;
    }
    path.add(arr[i]);
    subsets(arr, i + 1, path, result);
    path.remove(path.size() - 1);
    subsets(arr, i + 1, path, result);
}
```

---

## 8. \( O(n!) \) — Factorial

### 8.1 Meaning

- Even worse than exponential. Typical when generating **all permutations** of \( n \) elements.

### 8.2 Time: Examples

- **All permutations** of \( n \) elements: \( n! \) permutations.
- **Brute-force TSP** (traveling salesman): try all orderings of cities.

### 8.3 Code Example

```java
// Generate all permutations — O(n! * n) time (n! permutations, O(n) per permutation)
void permute(int[] arr, int start, List<List<Integer>> result) {
    if (start == arr.length) {
        result.add(arrayToList(arr));
        return;
    }
    for (int i = start; i < arr.length; i++) {
        swap(arr, start, i);
        permute(arr, start + 1, result);
        swap(arr, start, i);
    }
}
```

---

## 9. Order of Growth (Quick Reference)

From slowest to fastest (for large \( n \)):

\[
O(1) < O(\log n) < O(n) < O(n \log n) < O(n^2) < O(n^3) < O(2^n) < O(n!)
\]

---

## 10. Interview Tips

- **State \( n \)**: "\( n \) is the length of the array."
- **Prefer tight bound**: Say "\( O(\log n) \)" for binary search, not "\( O(n) \)."
- **Mention space**: "Time \( O(n) \), space \( O(1) \) extra."
- **Amortized when relevant**: "ArrayList add is amortized \( O(1) \)."
- **Worst vs average**: "Quick sort is \( O(n^2) \) worst case, \( O(n \log n) \) average."

Use this file with [07_Interview_Cheatsheet_And_FAQ.md](07_Interview_Cheatsheet_And_FAQ.md) for a quick recap before interviews.
