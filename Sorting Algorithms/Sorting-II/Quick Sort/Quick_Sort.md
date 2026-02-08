## Quick Sort – Complete Guide

### 1. Intuition and Core Idea

Quick Sort is a **divide-and-conquer** comparison-based sorting algorithm.

- **Intuition**:
  - **Choose a pivot** (often the last or first element).
  - **Partition**: Rearrange the array so that all elements **smaller than the pivot** are on its left, and all **greater** are on its right. The pivot ends up in its **final sorted position**.
  - **Recurse**: Apply Quick Sort on the left part and on the right part (excluding the pivot).

Think of it as: pick one element (pivot), put it in the right place, then sort everything to its left and everything to its right.

---

### 2. Problem Statement

Given an array of `n` integers, rearrange the elements such that they are in **sorted order** (usually ascending).

- **Input**: An integer array, e.g. `[5, 2, 4, 1, 3]`
- **Output**: Sorted array, e.g. `[1, 2, 3, 4, 5]`

---

### 3. Approach (Partition and Conquer)

#### 3.1. Idea

1. **Base case**: If the segment has 0 or 1 element, it is already sorted.
2. **Pivot**: Choose an element (e.g. last element) as pivot.
3. **Partition**: Rearrange so that elements &lt; pivot are on the left, elements &gt; pivot on the right; pivot in between.
4. **Recurse**: Quick sort the left segment and the right segment.

Partition can be done in-place using two pointers or a single scan (Lomuto or Hoare partition scheme).

#### 3.2. Algorithm (Step-by-Step)

For an array `arr` from index `low` to `high`:

1. If `low >= high`, return.
2. Choose pivot (e.g. `arr[high]`).
3. Partition: rearrange so pivot is in correct position; get pivot index `pivotIndex`.
4. `quickSort(arr, low, pivotIndex - 1)`
5. `quickSort(arr, pivotIndex + 1, high)`

#### 3.3. Pseudocode (Lomuto Partition)

```text
quickSort(arr, low, high):
    if low < high:
        pivotIndex = partition(arr, low, high)
        quickSort(arr, low, pivotIndex - 1)
        quickSort(arr, pivotIndex + 1, high)

partition(arr, low, high):
    pivot = arr[high]
    i = low - 1
    for j from low to high - 1:
        if arr[j] <= pivot:
            i++
            swap(arr[i], arr[j])
    swap(arr[i + 1], arr[high])
    return i + 1
```

#### 3.4. Java Example (Matches Your `Quick_Sort.java`)

```java
public static void quickSort(int[] arr, int low, int high) {
    if(low < high) {
        int pivotIndex = partition(arr, low, high);
        quickSort(arr, low, pivotIndex - 1);
        quickSort(arr, pivotIndex + 1, high);
    }
}

public static int partition(int[] arr, int low, int high) {
    int pivot = arr[high];
    int i = low - 1;

    for(int j=low; j<high; j++) {
        if(arr[j] <= pivot) {
            i++;
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
        }
    }

    int temp = arr[i+1];
    arr[i+1] = arr[high];
    arr[high] = temp;

    return i+1;
}
```

#### 3.5. Complexity

- **Time Complexity**:
  - Worst case (e.g. already sorted, pivot always smallest/largest): \(O(n^2)\)
  - Average case: \(O(n \log n)\)
  - Best case (pivot divides roughly in half): \(O(n \log n)\)
- **Space Complexity**: \(O(\log n)\) for recursion stack (average); \(O(n)\) worst case.

---

### 4. Detailed Example with Dry Run

Sort in **ascending** order (pivot = last element):

```text
Input: [5, 2, 4, 1, 3]
```

#### 4.1. First Call: quickSort(arr, 0, 4)

- Pivot = `arr[4] = 3`
- Partition: move elements ≤ 3 to the left.
  - j=0: 5 > 3 → no swap
  - j=1: 2 ≤ 3 → swap with i+1 → i=0, swap arr[0], arr[1] → `[2, 5, 4, 1, 3]`
  - j=2: 4 > 3 → no swap
  - j=3: 1 ≤ 3 → swap with i+1 → i=1, swap arr[1], arr[3] → `[2, 1, 4, 5, 3]`
  - Place pivot: swap arr[i+1]=arr[2] with arr[high]=arr[4] → `[2, 1, 3, 5, 4]`
- pivotIndex = 2

Recurse: quickSort(arr, 0, 1) and quickSort(arr, 3, 4).

#### 4.2. Left: quickSort(arr, 0, 1)

- Pivot = arr[1] = 1
- Partition: 2 > 1 → no swap; place pivot → `[1, 2, 3, 5, 4]`, pivotIndex = 0.
- Recurse on (0,-1) and (1,1); base cases.

#### 4.3. Right: quickSort(arr, 3, 4)

- Pivot = arr[4] = 4
- Partition: 5 > 4 → no swap; place pivot → `[1, 2, 3, 4, 5]`, pivotIndex = 3.
- Recurse; base cases.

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
- With last-element pivot, already-sorted input gives worst-case \(O(n^2)\); random pivot or median-of-three improves this.

---

### 6. When to Use Quick Sort

- **Good for**:
  - Average-case \(O(n \log n)\) and in-place (excluding stack).
  - General-purpose sorting when stability is not required.
  - Cache-friendly behavior in practice.

- **Not ideal for**:
  - When worst-case \(O(n^2)\) is unacceptable (use Merge Sort or randomized pivot).
  - When **stable** sort is required (use Merge Sort).

---

### 7. Key Takeaways for Future Revision

- **Core concept**: Choose pivot, partition so smaller elements are left and larger right, then recurse on both sides.
- **Partition**: Lomuto (last as pivot) or Hoare; in-place rearrangement.
- **Complexity**: Average \(O(n \log n)\), worst \(O(n^2)\); space \(O(\log n)\) stack.
- **Unstable**: In general, Quick Sort is not stable.

Re-read sections 3 and 4, then look at `Quick_Sort.java` to align the code with this explanation.

---

### For the interview

- **One-liner**: Pick a pivot, partition so smaller elements are left and larger right, then recursively sort both sides.
- **Time**: Average O(n log n), worst O(n²) (e.g. sorted input with last-element pivot). **Space**: O(log n) to O(n) recursion stack.
- **Stable**: No (in-place partitioning doesn’t preserve order of equals).
- **Common questions**: *When does Quick Sort hit O(n²)?* (Bad pivot choice, e.g. always min/max; sorted/reverse input with last pivot.) *Quick Sort vs Merge Sort?* (Quick: in-place, cache-friendly, average O(n log n); Merge: stable, guaranteed O(n log n), uses O(n) extra space.)
