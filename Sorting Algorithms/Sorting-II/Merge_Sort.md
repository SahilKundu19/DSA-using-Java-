## Merge Sort – Complete Guide

### 1. Intuition and Core Idea

Merge Sort is a **divide-and-conquer** comparison-based sorting algorithm.

- **Intuition**:
  - **Divide**: Split the array into two halves (and keep splitting until each subarray has at most one element).
  - **Conquer**: Each single-element array is trivially sorted.
  - **Merge**: Combine two sorted subarrays into one sorted array by repeatedly taking the smaller of the two front elements.

Think of it as: break the problem into tiny pieces (one element each), then merge sorted pieces back together in order.

---

### 2. Problem Statement

Given an array of `n` integers, rearrange the elements such that they are in **sorted order** (usually ascending).

- **Input**: An integer array, e.g. `[5, 2, 4, 1, 3]`
- **Output**: Sorted array, e.g. `[1, 2, 3, 4, 5]`

---

### 3. Approach (Divide and Conquer)

#### 3.1. Idea

1. **Base case**: If the array has 0 or 1 element, it is already sorted.
2. **Divide**: Find the middle index and split into left and right halves.
3. **Recurse**: Sort the left half and the right half (using Merge Sort).
4. **Merge**: Merge the two sorted halves into one sorted array using a two-pointer merge.

The merge step: use two pointers at the start of each sorted half; compare elements and put the smaller one into the result; advance the pointer that was used. Copy any remaining elements.

#### 3.2. Algorithm (Step-by-Step)

For an array `arr` from index `low` to `high`:

1. If `low >= high`, return (base case).
2. `mid = (low + high) / 2`
3. Recursively sort `arr[low..mid]`
4. Recursively sort `arr[mid+1..high]`
5. Merge `arr[low..mid]` and `arr[mid+1..high]` into a single sorted segment (using auxiliary space).

#### 3.3. Pseudocode

```text
mergeSort(arr, low, high):
    if low >= high:
        return
    mid = (low + high) / 2
    mergeSort(arr, low, mid)
    mergeSort(arr, mid+1, high)
    Merge(arr, low, mid, high)

Merge(arr, low, mid, high):
    left = low
    right = mid+1
    temp = empty list
    while left <= mid and right <= high:
        if arr[left] <= arr[right]:
            add arr[left] to temp, then left++
        else:
            add arr[right] to temp, then right++
    while left <= mid:
        add arr[left] to temp, then left++
    while right <= high:
        add arr[right] to temp, then right++
    for i from low to high:
        arr[i] = temp.get(i - low)
```

#### 3.4. Java Example (Matches Your `Merge_Sort.java`)

```java
public static void mergeSort(int[] arr, int low, int high) {
    if(low >= high) {
        return;
    }

    int mid = (low + high) / 2;

    mergeSort(arr, low, mid);
    mergeSort(arr, mid+1, high);
    Merge(arr, low, mid, high);
}

public static void Merge(int[] arr, int low, int mid, int high) {
    int left = low;
    int right = mid+1;

    List<Integer> temp = new ArrayList<>();

    while(left <= mid && right <= high) {
        if(arr[left] <= arr[right]) {
            temp.add(arr[left++]);
        }
        else {
            temp.add(arr[right++]);
        }
    }

    while(left <= mid) {
        temp.add(arr[left++]);
    }

    while(right <= high) {
        temp.add(arr[right++]);
    }

    for(int i=low; i<=high; i++) {
        arr[i] = temp.get(i-low);
    }
}
```

#### 3.5. Complexity

- **Time Complexity**:
  - Worst case: \(O(n \log n)\)
  - Average case: \(O(n \log n)\)
  - Best case: \(O(n \log n)\)
- **Space Complexity**: \(O(n)\) (for temporary list used in merge)

---

### 4. Detailed Example with Dry Run

Sort in **ascending** order:

```text
Input: [5, 2, 4, 1]
```

#### 4.1. Divide Phase

- Split: `[5, 2]` and `[4, 1]`
- Split `[5, 2]` → `[5]` and `[2]`
- Split `[4, 1]` → `[4]` and `[1]`

#### 4.2. Merge Phase

- Merge `[5]` and `[2]` → `[2, 5]`
- Merge `[4]` and `[1]` → `[1, 4]`
- Merge `[2, 5]` and `[1, 4]`:
  - Compare 2 and 1 → take 1 → `[1, ...]`
  - Compare 2 and 4 → take 2 → `[1, 2, ...]`
  - Compare 5 and 4 → take 4 → `[1, 2, 4, ...]`
  - Remaining: 5 → `[1, 2, 4, 5]`

**Final**: `[1, 2, 4, 5]`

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

---

### 6. When to Use Merge Sort

- **Good for**:
  - Guaranteed \(O(n \log n)\) time regardless of input.
  - When **stable** sorting is required (equal elements keep relative order).
  - Sorting linked lists (merge step doesn’t need random access).
  - External sorting (large data that doesn’t fit in memory).

- **Not ideal for**:
  - Very small arrays (overhead of recursion and extra space).
  - When \(O(1)\) extra space is mandatory (use in-place variants or Quick Sort with care).

---

### 7. Key Takeaways for Future Revision

- **Core concept**: Divide array into halves, sort each half recursively, then merge two sorted halves.
- **Base case**: Subarray of size 0 or 1 is already sorted.
- **Merge step**: Two pointers (left, right), single temp list; compare and append smaller element; copy remainder; copy temp back to arr.
- **Complexity**: Time \(O(n \log n)\), space \(O(n)\).
- **Stable**: Yes.

If you forget the details, re-read sections 3 and 4, then look at `Merge_Sort.java` – the code will match this explanation.

---

### For the interview

- **One-liner**: Divide array into halves, sort each half recursively, then merge two sorted halves using two pointers.
- **Time**: O(n log n) best, average, and worst. **Space**: O(n) for the temporary merge array.
- **Stable**: Yes (use ≤ when comparing in merge).
- **Common questions**: *Why is Merge Sort always O(n log n)?* (Division gives log n levels; each level does O(n) work in merge.) *When to prefer it over Quick Sort?* (When stability or guaranteed O(n log n) matters; linked lists; external sorting.)
