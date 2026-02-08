# Interview Cheatsheet and FAQ — Time and Space Complexity

A **quick reference** and **frequently asked interview questions** for time and space complexity. Use for last-minute revision and to answer “What is the time/space complexity?” and “Why?” confidently.

---

## Part 1: One-Page Cheatsheet

### Asymptotic Notation

| Notation | Meaning | Use |
|----------|--------|-----|
| **Big-O** \( O(g(n)) \) | Upper bound (worst case) | “At most this fast.” |
| **Big-Omega** \( \Omega(g(n)) \) | Lower bound (best case) | “At least this fast.” |
| **Big-Theta** \( \Theta(g(n)) \) | Tight bound | “Exactly this fast.” |

- **Drop constants** and **lower-order terms**: \( 5n^2 + 3n \to O(n^2) \).
- **Order** (slow → fast): \( O(1) < O(\log n) < O(n) < O(n \log n) < O(n^2) < O(2^n) < O(n!) \).

### Time Complexity by Code Pattern

| Pattern | Time | Example |
|---------|------|--------|
| Single loop, \( O(1) \) per iteration | \( O(n) \) | Linear search, one pass |
| Two nested loops over \( n \) | \( O(n^2) \) | Bubble sort, all pairs |
| Loop with `i *= 2`, \( O(1) \) per iteration | \( O(\log n) \) | Binary search (iterative) |
| Recursion: one call per step | \( O(n) \) | Factorial, single branch |
| Recursion: two halves, \( O(n) \) combine | \( O(n \log n) \) | Merge sort |
| Recursion: two full branches | \( O(2^n) \) or similar | Naive Fibonacci |
| Binary search (half range) | \( O(\log n) \) | Sorted array search |

### Space Complexity

- **In-place** = \( O(1) \) extra (excluding input/output).
- **One extra array of size \( n \)** = \( O(n) \) space.
- **Recursion**: stack depth × space per frame (e.g. depth \( \log n \) → \( O(\log n) \) stack).
- **State convention**: “I’m counting auxiliary/extra space only.”

### Common Algorithms (Worst Case Unless Stated)

| Algorithm | Time | Space |
|-----------|------|--------|
| Linear search | \( O(n) \) | \( O(1) \) |
| Binary search | \( O(\log n) \) | \( O(1) \) iterative / \( O(\log n) \) recursive |
| Bubble / Selection / Insertion sort | \( O(n^2) \) | \( O(1) \) |
| Merge sort | \( O(n \log n) \) | \( O(n) \) |
| Quick sort | \( O(n^2) \) worst, \( O(n \log n) \) average | \( O(\log n) \) to \( O(n) \) stack |
| Heap sort | \( O(n \log n) \) | \( O(1) \) |
| DFS / BFS (graph) | \( O(V + E) \) | \( O(V) \) |

### Common Data Structures (Average Unless Stated)

| Structure | get / lookup | add / insert | remove |
|-----------|--------------|--------------|--------|
| Array (by index) | \( O(1) \) | \( O(n) \) at index | \( O(n) \) |
| ArrayList (end) | \( O(1) \) | \( O(1) \) amortized | \( O(n) \) at index |
| LinkedList (by index) | \( O(n) \) | \( O(1) \) at ends | \( O(1) \) at node |
| HashMap | \( O(1) \) | \( O(1) \) | \( O(1) \) |
| TreeSet / TreeMap | \( O(\log n) \) | \( O(\log n) \) | \( O(\log n) \) |
| PriorityQueue (heap) | \( O(1) \) peek | \( O(\log n) \) | \( O(\log n) \) poll |

---

## Part 2: Frequently Asked Interview Questions

### Q1: What is Big-O? Why do we use it?

**Answer**: Big-O describes an **upper bound** on growth: \( f(n) = O(g(n)) \) means from some \( n_0 \) onward, \( f(n) \leq c \cdot g(n) \) for some constant \( c \). We use it to describe **worst-case** time or space so we can compare algorithms without running them and ignore constants and lower-order terms.

---

### Q2: What is the difference between Big-O, Omega, and Theta?

**Answer**: **Big-O** = upper bound (worst case); **Big-Omega** = lower bound (best case); **Big-Theta** = tight bound (both upper and lower). Example: linear search is \( O(n) \) worst, \( \Omega(1) \) best; merge sort is \( \Theta(n \log n) \) (best and worst).

---

### Q3: Why do we usually analyze worst-case time?

**Answer**: Worst case gives a **guarantee** for any input; we don’t need to assume a distribution of inputs. It’s also easier to analyze for many algorithms (e.g. sorting: worst-case comparisons).

---

### Q4: What is the time complexity of merge sort? Why?

**Answer**: **Time** \( O(n \log n) \). Recurrence: \( T(n) = 2T(n/2) + O(n) \). By Master Theorem (Case 2), \( T(n) = \Theta(n \log n) \). **Space** \( O(n) \) for the temporary array plus \( O(\log n) \) recursion stack.

---

### Q5: What is the time complexity of quick sort? Best and worst case?

**Answer**: **Average** \( O(n \log n) \), **worst** \( O(n^2) \). Worst case when pivot is always smallest or largest (e.g. sorted array, bad pivot choice): \( T(n) = T(n-1) + O(n) \Rightarrow O(n^2) \). Best case when pivot is roughly median: \( T(n) = 2T(n/2) + O(n) \Rightarrow O(n \log n) \).

---

### Q6: What does “in-place” mean? Give an example.

**Answer**: **In-place** means the algorithm uses only **\( O(1) \) extra (auxiliary) space** (excluding input and often output). Example: bubble sort, insertion sort, heap sort. Merge sort is **not** in-place because it needs an \( O(n) \) temporary array.

---

### Q7: Why is HashMap lookup O(1) on average?

**Answer**: With a good hash function and load factor, keys are distributed across buckets so the **average** bucket size is \( O(1) \). Lookup is: compute hash \( O(1) \), index bucket \( O(1) \), scan bucket \( O(1) \) on average. **Worst case** (many collisions) can be \( O(n) \).

---

### Q8: What is amortized time? Give an example.

**Answer**: **Amortized** = average cost per operation over a **worst-case sequence** of operations. Example: **ArrayList add**: most appends are \( O(1) \); when the array is full, resize is \( O(n) \). Over \( n \) appends, total work is \( O(n) \), so **amortized \( O(1) \) per add**.

---

### Q9: What is the space complexity of recursion? Example.

**Answer**: Space = (space per stack frame) × (maximum recursion depth). Example: **factorial** \( T(n) = n \times T(1) \): depth \( n \), \( O(1) \) per frame → **\( O(n) \) space**. Binary search: depth \( O(\log n) \) → **\( O(\log n) \) space**.

---

### Q10: Comparison-based sorting — can we do better than O(n log n)?

**Answer**: **No** (in the comparison model). Any comparison-based sort has a decision tree with \( n! \) leaves (one per permutation). Height is \( \Omega(\log n!) = \Omega(n \log n) \), so **worst-case** comparisons are \( \Omega(n \log n) \). Merge sort and heap sort achieve \( \Theta(n \log n) \); they are **optimal** in the comparison model.

---

### Q11: What is the Master Theorem? When do we use it?

**Answer**: The **Master Theorem** solves recurrences of the form \( T(n) = a\,T(n/b) + f(n) \) with \( a \geq 1 \), \( b > 1 \). It compares \( f(n) \) with \( n^{\log_b a} \) and gives \( \Theta \) in three cases (smaller, equal, larger). We use it for **divide-and-conquer** algorithms (merge sort, binary search, etc.).

---

### Q12: Time and space complexity of DFS on a graph?

**Answer**: **Time** \( O(V + E) \): each vertex and edge visited at most once (with visited set). **Space** \( O(V) \): visited set, and recursion stack or explicit stack can have up to \( V \) vertices (e.g. a path). For adjacency list, total is \( O(V + E) \).

---

## Part 3: Quick Tips for Interviews

1. **Always define \( n \)** (e.g. “\( n \) is the length of the array”).
2. **State worst case** when giving Big-O (“worst-case time is \( O(n^2) \)”).
3. **Mention space** (“space is \( O(1) \) extra” or “\( O(n) \) for the temp array”).
4. **Clarify convention** (“I’m counting auxiliary space only” or “excluding the output array”).
5. **Justify briefly** (“Two nested loops over \( n \), so \( O(n^2) \)” or “By Master Theorem Case 2”).
6. **Trade-offs**: “We use \( O(n) \) space to get \( O(n) \) time via a hash map.”

Use this file with [04_Common_Complexity_Classes_With_Examples.md](04_Common_Complexity_Classes_With_Examples.md) and [06_Data_Structures_Operations_Complexity.md](06_Data_Structures_Operations_Complexity.md) for a complete interview-ready reference.
