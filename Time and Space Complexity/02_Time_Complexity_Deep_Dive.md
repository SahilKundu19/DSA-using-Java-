# Time Complexity — Deep Dive

How to **define**, **count**, and **express** time complexity: best, average, and worst case; what counts as a "basic operation"; and how loops and recursion affect the final Big-O.

---

## 1. What Is Time Complexity?

**Time complexity** describes how the **number of basic operations** (or steps) performed by an algorithm grows as a function of the **input size** \( n \), as \( n \to \infty \).

- We express it using **asymptotic notation** (usually Big-O for worst case).
- We **do not** measure actual clock time (that depends on hardware, OS, etc.).
- We **do** count things like: comparisons, assignments, arithmetic operations, array accesses, method calls (each call may do more operations).

---

## 2. Input Size \( n \)

\( n \) must be clearly defined for the problem:

| Problem type | Typical \( n \) |
|--------------|------------------|
| Single array | Length of the array |
| Two arrays | Often \( n = \text{size of larger} \) or \( n_1 + n_2 \) |
| String | Length of the string |
| Matrix | Rows, columns, or total elements (e.g. \( n = r \times c \)) |
| Graph | Number of vertices \( V \), or edges \( E \), or both |
| Tree | Number of nodes |
| Integer input | Number of bits, or the value (for bit/arithmetic algorithms) |

Always state what \( n \) is when you give complexity (e.g. "\( O(n) \) where \( n \) is the array length").

---

## 3. Best, Average, and Worst Case

### 3.1 Definitions

- **Best case**: Input for which the algorithm does the **fewest** operations. Example: linear search when the key is at index 0.
- **Worst case**: Input for which the algorithm does the **most** operations. Example: linear search when the key is at the last index or absent.
- **Average case**: Expected number of operations over some **distribution of inputs** (e.g. uniform random). Often harder to analyze; sometimes we assume a simple model (e.g. key equally likely at any index).

### 3.2 Why We Focus on Worst Case

- **Upper bound** on running time for any input.
- **No need to assume** a particular input distribution.
- **Easier to analyze** for many algorithms (e.g. sorting: worst-case comparisons).
- In interviews, **worst-case time in Big-O** is the standard (e.g. "this solution is \( O(n^2) \) time").

### 3.3 Notation in Practice

- **Time**: "Time complexity is \( O(n^2) \)" usually means **worst-case** time.
- **Best case** can be stated separately: "Best case \( \Omega(1) \), worst case \( O(n) \)."
- **Average case** when relevant: "Average case \( O(n) \) under uniform random order."

---

## 4. What Counts as a "Basic Operation"?

We count **elementary steps** that take **bounded time** (independent of input size in the abstract model):

- **Comparisons**: \( a < b \), `arr[i] == key`.
- **Assignments**: `x = 5`, `arr[i] = val`.
- **Arithmetic**: `i + 1`, `mid = (low + high) / 2`.
- **Array/index access**: `arr[i]`, `list.get(i)` (we often count as one step).
- **Method/function call**: One step for the call; the **body** of the method adds its own steps.

We **do not** usually count:

- **Constant-time blocks** separately once we use Big-O (e.g. 3 vs 5 operations → still \( O(1) \) per call).
- **Implementation details** like CPU cycles; we stay at the level of "comparisons" or "operations."

---

## 5. Counting Operations: Loops

### 5.1 Single Loop

A loop that runs \( n \) times, with \( O(1) \) work per iteration:

- **Total time** = \( n \times O(1) = O(n) \).

Example: linear search, single pass over an array.

### 5.2 Nested Loops (Independent Bounds)

- **Inner loop** runs \( m \) times per outer iteration; **outer loop** runs \( n \) times.
- If each iteration does \( O(1) \) work: total \( O(n \times m) \).
- If \( m = n \): \( O(n^2) \).

Example: bubble sort (two nested loops over \( n \)).

### 5.3 Nested Loops (Inner Bound Depends on Outer)

- Example: for `i = 0` to `n-1`, for `j = i+1` to `n-1`. Inner loop runs \( (n - 1) + (n - 2) + \cdots + 1 = \frac{n(n-1)}{2} = \Theta(n^2) \).
- So total time \( O(n^2) \).

### 5.4 Loop with Logarithmic Iterations

- If the loop variable **doubles** (or multiplies by a constant) each time: iterations ≈ \( \log n \) (e.g. `for (i = 1; i <= n; i *= 2)`).
- If each iteration does \( O(1) \) work: **total** \( O(\log n) \).
- If each iteration does \( O(n) \) work (e.g. full scan): **total** \( O(n \log n) \).

---

## 6. Counting Operations: Recursion

- **Time** = (number of recursive calls) × (work per call) + (work in current call).
- **Number of calls** can be from a recurrence (e.g. \( T(n) = 2T(n/2) + O(n) \Rightarrow T(n) = O(n \log n) \)).

### 6.1 Single Branch (e.g. Factorial)

- \( T(n) = T(n-1) + O(1) \Rightarrow T(n) = O(n) \) (linear chain of calls).

### 6.2 Two Branches (e.g. Binary Tree Traversal)

- One call per node, \( O(1) \) work per node (excluding recursion): \( O(n) \) where \( n \) = number of nodes.

### 6.3 Divide-and-Conquer (e.g. Merge Sort)

- \( T(n) = 2T(n/2) + O(n) \Rightarrow T(n) = O(n \log n) \). (See [05_Recurrence_Relations_And_Master_Theorem.md](05_Recurrence_Relations_And_Master_Theorem.md).)

### 6.4 Multiple Branches (e.g. Naive Fibonacci)

- \( T(n) = T(n-1) + T(n-2) + O(1) \Rightarrow \) exponential number of calls, \( O(2^n) \) or \( O(\phi^n) \).

---

## 7. Sum and Product of Steps

- **Sequential blocks**: Do \( O(A) \) then \( O(B) \) → total \( O(A + B) \). Simplify to the **dominant** term: \( O(n + n^2) = O(n^2) \).
- **Nested work**: For each of \( O(B) \) iterations, do \( O(A) \) work → total \( O(A \cdot B) \). Example: two nested loops, \( n \) each → \( O(n^2) \).

---

## 8. Common Patterns (Interview Cheat Sheet)

| Code pattern | Typical time |
|--------------|---------------|
| Single loop, \( O(1) \) per iteration | \( O(n) \) |
| Two nested loops over \( n \) | \( O(n^2) \) |
| Loop with `i *= 2`, \( O(1) \) per iteration | \( O(\log n) \) |
| Loop with `i *= 2`, full scan per iteration | \( O(n \log n) \) |
| Recursion: one call per step (e.g. `f(n-1)`) | \( O(n) \) |
| Recursion: two halves (e.g. merge sort) | \( O(n \log n) \) |
| Recursion: two full branches (e.g. naive Fibonacci) | \( O(2^n) \) or similar |
| Binary search (half range each time) | \( O(\log n) \) |

---

## 9. Amortized Time

Some operations are **sometimes expensive** but **often cheap** (e.g. dynamic array append: usually \( O(1) \), occasionally \( O(n) \) when resizing). **Amortized time** is the average cost per operation over a **worst-case sequence** of operations (e.g. \( n \) appends → total \( O(n) \), so amortized \( O(1) \) per append).

- **When to mention**: ArrayList `add`, HashMap insert, splay tree operations.
- **Interview**: "Amortized \( O(1) \) per insert" means a sequence of \( n \) inserts is \( O(n) \), even though one insert might be \( O(n) \).

---

## 10. Summary

- **Time complexity** = growth of **number of basic operations** with input size \( n \).
- **\( n \)** must be clearly defined (array length, nodes, etc.).
- **Worst case** is usually what we report in Big-O.
- **Loops**: multiply (iterations × work per iteration); **sequential blocks**: add and keep dominant term.
- **Recursion**: set up a recurrence or count total work over all calls.
- **Amortized** = average cost per operation over a worst-case sequence.

---

## For the interview

- Define **n** first (e.g. "n = length of the array"). State **worst-case** time in Big-O unless the question asks for best/average.
- For **amortized** (e.g. ArrayList add), say "O(1) amortized" and briefly: "a sequence of n inserts is O(n), though one insert can be O(n) when resizing."
