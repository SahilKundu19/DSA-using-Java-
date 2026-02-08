# Recurrence Relations and the Master Theorem

How to **set up** and **solve** recurrence relations for divide-and-conquer algorithms (merge sort, quick sort, binary search). The **Master Theorem** gives quick answers for many recurrences; substitution and recursion-tree methods are also covered.

---

## 1. Why Recurrences?

Many algorithms are **recursive** and do:

- A **constant** number of recursive calls on **smaller** inputs.
- **Extra work** (divide + combine) that we can express as a function of \( n \).

The **running time** \( T(n) \) then satisfies a **recurrence** (equation that defines \( T(n) \) in terms of \( T \) on smaller inputs). Solving the recurrence gives the **Big-O** (or \( \Theta \)) for the algorithm.

---

## 2. Setting Up a Recurrence

### 2.1 Steps

1. **Identify** the input size \( n \) (e.g. length of array, number of nodes).
2. **Base case**: \( T(n) \) for small \( n \) (e.g. \( T(1) = O(1) \)).
3. **Recursive case**: How many subproblems? What size? What extra work?
   - Example: merge sort: two subproblems of size \( n/2 \), plus \( O(n) \) merge → \( T(n) = 2T(n/2) + O(n) \).

### 2.2 Common Patterns

| Algorithm | Recurrence | Solution |
|-----------|------------|----------|
| Binary search | \( T(n) = T(n/2) + O(1) \) | \( O(\log n) \) |
| Merge sort | \( T(n) = 2T(n/2) + O(n) \) | \( O(n \log n) \) |
| Quick sort (average) | \( T(n) = T(n/2) + T(n/2) + O(n) \) (balanced) | \( O(n \log n) \) |
| Quick sort (worst) | \( T(n) = T(n-1) + O(n) \) (one empty side) | \( O(n^2) \) |
| Naive Fibonacci | \( T(n) = T(n-1) + T(n-2) + O(1) \) | \( O(2^n) \) or \( O(\phi^n) \) |
| Tree traversal | \( T(n) = 2T(n/2) + O(1) \) (balanced tree) | \( O(n) \) (total work over all nodes) |

---

## 3. Master Theorem (Standard Form)

The **Master Theorem** applies to recurrences of the form:

\[
T(n) = a\,T(n/b) + f(n),
\]

where:

- \( a \geq 1 \), \( b > 1 \) (constants).
- \( T(n/b) \) means either \( T(\lfloor n/b \rfloor) \) or \( T(\lceil n/b \rceil) \) (rounding doesn’t change the result).
- \( f(n) \) is the “combine” (or “divide”) cost.

Let \( c_{\text{crit}} = \log_b a \). Then compare \( f(n) \) with \( n^{c_{\text{crit}}} \):

### 3.1 Case 1: \( f(n) = O(n^{c_{\text{crit}} - \varepsilon}) \) for some \( \varepsilon > 0 \)

- **Interpretation**: Combine work is **smaller** than the work at the leaves (which is \( \Theta(n^{c_{\text{crit}}}) \)).
- **Solution**: \( T(n) = \Theta(n^{c_{\text{crit}}}) = \Theta(n^{\log_b a}) \).

### 3.2 Case 2: \( f(n) = \Theta(n^{c_{\text{crit}}}) \)

- **Interpretation**: Combine work is **same order** as leaf work.
- **Solution**: \( T(n) = \Theta(n^{c_{\text{crit}}} \log n) = \Theta(n^{\log_b a} \log n) \).

### 3.3 Case 3: \( f(n) = \Omega(n^{c_{\text{crit}} + \varepsilon}) \) for some \( \varepsilon > 0 \), and **regularity**: \( a\,f(n/b) \leq k\,f(n) \) for some \( k < 1 \) and large \( n \)

- **Interpretation**: Combine work **dominates**; recurrence is driven by \( f(n) \).
- **Solution**: \( T(n) = \Theta(f(n)) \).

---

## 4. Examples Using the Master Theorem

### 4.1 Merge Sort: \( T(n) = 2T(n/2) + O(n) \)

- \( a = 2 \), \( b = 2 \), \( f(n) = O(n) \).
- \( c_{\text{crit}} = \log_2 2 = 1 \). So \( n^{c_{\text{crit}}} = n \).
- \( f(n) = O(n) = \Theta(n^1) \) → **Case 2**.
- **Result**: \( T(n) = \Theta(n \log n) \).

### 4.2 Binary Search: \( T(n) = T(n/2) + O(1) \)

- \( a = 1 \), \( b = 2 \), \( f(n) = O(1) \).
- \( c_{\text{crit}} = \log_2 1 = 0 \). So \( n^{c_{\text{crit}}} = n^0 = 1 \).
- \( f(n) = O(1) = \Theta(1) \) → **Case 2** (or Case 1 with \( n^0 \)).
- **Result**: \( T(n) = \Theta(\log n) \).

### 4.3 \( T(n) = 2T(n/2) + O(n^2) \)

- \( a = 2 \), \( b = 2 \), \( c_{\text{crit}} = 1 \), \( n^{c_{\text{crit}}} = n \).
- \( f(n) = O(n^2) \) is \( \Omega(n^{1+\varepsilon}) \) (e.g. \( \varepsilon = 1 \)). Regularity holds (e.g. \( 2 \cdot (n/2)^2 = n^2/2 \leq k\,n^2 \) for \( k = 1/2 \)).
- **Case 3** → **Result**: \( T(n) = \Theta(n^2) \).

### 4.4 \( T(n) = 4T(n/2) + O(n) \)

- \( a = 4 \), \( b = 2 \), \( c_{\text{crit}} = \log_2 4 = 2 \), \( n^{c_{\text{crit}}} = n^2 \).
- \( f(n) = O(n) = O(n^{2-\varepsilon}) \) with \( \varepsilon = 1 \) → **Case 1**.
- **Result**: \( T(n) = \Theta(n^2) \).

---

## 5. When the Master Theorem Doesn’t Apply

- **Recurrences not in the form** \( a\,T(n/b) + f(n) \): e.g. \( T(n) = T(n-1) + O(n) \), \( T(n) = 2T(n/2) + n\log n \).
- **Substitution method**: Guess \( T(n) = O(g(n)) \) (or \( \Theta(g(n)) \)) and prove by induction.
- **Recursion tree**: Draw the tree, sum work per level, then sum over levels (or use as intuition before substitution).

### 5.1 Example: \( T(n) = T(n-1) + O(n) \)

- Unrolling: \( T(n) = O(n) + O(n-1) + \cdots + O(1) = O(n^2) \).
- So **quick sort worst case** (one side empty): \( T(n) = O(n^2) \).

### 5.2 Example: \( T(n) = 2T(n/2) + O(n \log n) \)

- Master Theorem: \( f(n) = n\log n \) is **not** \( O(n^{1-\varepsilon}) \), and **not** \( \Theta(n) \); it’s between. So standard Master Theorem doesn’t give a direct answer.
- Can use **extended** Master Theorem or recursion tree: work per level is \( O(n \log n) \), depth \( O(\log n) \) → \( T(n) = O(n \log^2 n) \).

---

## 6. Summary Table (Interview Cheat Sheet)

| Recurrence | Master case | \( T(n) \) |
|------------|-------------|------------|
| \( T(n) = T(n/2) + O(1) \) | Case 2 | \( \Theta(\log n) \) |
| \( T(n) = 2T(n/2) + O(1) \) | Case 1 | \( \Theta(n) \) |
| \( T(n) = 2T(n/2) + O(n) \) | Case 2 | \( \Theta(n \log n) \) |
| \( T(n) = 2T(n/2) + O(n^2) \) | Case 3 | \( \Theta(n^2) \) |
| \( T(n) = 4T(n/2) + O(n) \) | Case 1 | \( \Theta(n^2) \) |
| \( T(n) = T(n-1) + O(n) \) | (unroll) | \( O(n^2) \) |

---

## 7. Interview Tips

- **Write the recurrence** first: “We have two subproblems of size \( n/2 \) and \( O(n) \) merge, so \( T(n) = 2T(n/2) + O(n) \).”
- **State Master Theorem** (or “by the Master Theorem”) and which case: “Case 2, so \( T(n) = \Theta(n \log n) \).”
- If **not** in Master form: “I’d unroll the recurrence or use a recursion tree to get \( O(n^2) \).”
- Knowing **merge sort** and **binary search** recurrences by heart saves time in interviews.
