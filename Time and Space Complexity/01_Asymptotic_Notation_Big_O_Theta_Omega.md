# Asymptotic Notation: Big-O, Big-Theta, Big-Omega

Formal definitions, intuition, and rules for **Big-O**, **Big-Theta (Θ)**, and **Big-Omega (Ω)**. Essential for precise complexity analysis and interview answers.

---

## 1. Why Asymptotic Notation?

- We care about **growth rate** as input size \( n \) tends to **infinity**, not exact operation counts.
- Constants (e.g. 2 vs 5 operations per element) and lower-order terms (e.g. \( + 3n \)) are **ignored** so we can compare algorithms by their dominant term.
- Asymptotic notation gives a **language** to say "this algorithm grows like \( n^2 \)" or "no worse than \( n \log n \)".

---

## 2. Big-O (Upper Bound — Worst Case)

### 2.1 Definition

\( f(n) = O(g(n)) \) **iff** there exist constants \( c > 0 \) and \( n_0 \geq 1 \) such that:

\[
f(n) \leq c \cdot g(n) \quad \text{for all } n \geq n_0.
\]

In words: **From some point \( n_0 \) onward, \( f(n) \) is bounded above by a constant multiple of \( g(n) \).**

### 2.2 Intuition

- Big-O = **upper bound** = "**does not grow faster than** \( g(n) \)."
- In practice we use it for **worst-case** time or space: "this algorithm is **at most** \( O(n^2) \)."
- Saying "binary search is \( O(n) \)" is **correct** (it doesn’t exceed linear), but "binary search is \( O(\log n) \)" is **tighter** and preferred.

### 2.3 Examples

- \( 5n^2 + 3n + 10 = O(n^2) \) — choose \( c = 6 \), \( n_0 = 10 \); then \( 5n^2 + 3n + 10 \leq 6n^2 \) for \( n \geq 10 \).
- \( 100n + 500 = O(n) \).
- \( \log n = O(n) \), \( n = O(n^2) \), \( n^2 = O(n^3) \).

### 2.4 Set Interpretation

Sometimes we write \( f(n) \in O(g(n)) \): \( O(g(n)) \) is the **set** of functions that grow no faster than \( g(n) \) (up to a constant factor). So "\( f(n) = O(g(n)) \)" means "\( f \) belongs to that set."

---

## 3. Big-Omega (Lower Bound — Best Case)

### 3.1 Definition

\( f(n) = \Omega(g(n)) \) **iff** there exist constants \( c > 0 \) and \( n_0 \geq 1 \) such that:

\[
f(n) \geq c \cdot g(n) \quad \text{for all } n \geq n_0.
\]

In words: **From some point onward, \( f(n) \) is bounded below by a constant multiple of \( g(n) \).**

### 3.2 Intuition

- Big-Omega = **lower bound** = "**grows at least as fast as** \( g(n) \)."
- Used for **best-case** or to say "this algorithm **cannot** be better than \( \Omega(g(n)) \)."
- Example: comparison-based sorting cannot do better than \( \Omega(n \log n) \) in the worst case.

### 3.3 Examples

- \( 5n^2 + 3n + 10 = \Omega(n^2) \) — for large \( n \), \( 5n^2 \) dominates; choose \( c = 5 \).
- \( 2^n + n^2 = \Omega(2^n) \).
- Linear search in an array: **best case** \( \Omega(1) \) (element at first index), **worst case** \( O(n) \).

---

## 4. Big-Theta (Tight Bound)

### 4.1 Definition

\( f(n) = \Theta(g(n)) \) **iff** \( f(n) = O(g(n)) \) **and** \( f(n) = \Omega(g(n)) \).

Equivalently: there exist constants \( c_1, c_2 > 0 \) and \( n_0 \geq 1 \) such that:

\[
c_1 \cdot g(n) \leq f(n) \leq c_2 \cdot g(n) \quad \text{for all } n \geq n_0.
\]

In words: **From some point onward, \( f(n) \) is sandwiched between two constant multiples of \( g(n) \).**

### 4.2 Intuition

- Big-Theta = **tight bound** = "**grows exactly like** \( g(n) \)" (same order of magnitude).
- When we say "merge sort is \( \Theta(n \log n) \)", we mean both best and worst case are proportional to \( n \log n \).
- Use \( \Theta \) when best and worst case coincide (or when we are stating the "typical" growth).

### 4.3 Examples

- \( 5n^2 + 3n + 10 = \Theta(n^2) \) — same as \( O(n^2) \) and \( \Omega(n^2) \).
- \( 2n + \log n = \Theta(n) \).
- Binary search (worst case): \( \Theta(\log n) \). Merge sort: \( \Theta(n \log n) \).

---

## 5. Little-o and Little-omega (Strict Bounds)

- **Little-o**: \( f(n) = o(g(n)) \) means \( f(n) \) grows **strictly slower** than \( g(n) \). Formally: \( \lim_{n \to \infty} \frac{f(n)}{g(n)} = 0 \). Example: \( n = o(n^2) \).
- **Little-omega**: \( f(n) = \omega(g(n)) \) means \( f(n) \) grows **strictly faster** than \( g(n) \). Formally: \( \lim_{n \to \infty} \frac{f(n)}{g(n)} = \infty \). Example: \( n^2 = \omega(n) \).

In interviews, Big-O/Θ/Ω are used far more than little-o/ω.

---

## 6. Summary Table

| Notation | Bound type | Meaning |
|----------|------------|--------|
| \( f(n) = O(g(n)) \) | Upper | \( f \) ≤ constant × \( g \) for large \( n \) |
| \( f(n) = \Omega(g(n)) \) | Lower | \( f \) ≥ constant × \( g \) for large \( n \) |
| \( f(n) = \Theta(g(n)) \) | Tight | \( f \) between two constant multiples of \( g \) |
| \( f(n) = o(g(n)) \) | Strict upper | \( f \) grows strictly slower than \( g \) |
| \( f(n) = \omega(g(n)) \) | Strict lower | \( f \) grows strictly faster than \( g \) |

---

## 7. Rules for Simplification (Interview-Ready)

1. **Drop constants**: \( 5n \to O(n) \), \( 100 \to O(1) \).
2. **Drop lower-order terms**: \( n^2 + n + 1 \to O(n^2) \).
3. **Sum rule**: If you do \( O(A) \) then \( O(B) \), total is \( O(A + B) \). Often simplifies to the **dominant** term: \( O(n + n^2) = O(n^2) \).
4. **Product rule**: Doing \( O(A) \) work for each of \( O(B) \) iterations gives \( O(A \cdot B) \) (e.g. nested loops).
5. **Logarithm base**: \( \log_a n = \frac{\log_b n}{\log_b a} \); constants don’t matter, so \( O(\log n) \) regardless of base.
6. **Order of common functions** (for large \( n \)):  
   \( O(1) < O(\log n) < O(n) < O(n \log n) < O(n^2) < O(n^3) < O(2^n) < O(n!) \).

---

## 8. Common Interview Pitfalls

- **Confusing worst case with Big-O**: Big-O is an upper bound; we *use* it for worst case, but the definition is "bounded above by \( c \cdot g(n) \)."
- **Saying "Big-O is worst case"**: More precise: "We use Big-O to describe worst-case time/space."
- **Over-specifying**: Prefer \( O(n^2) \) over \( O(2n^2 + 5n) \); drop constants and lower-order terms.
- **Mixing input measures**: Be clear what \( n \) is (e.g. length of array, number of nodes, number of edges).

---

## 9. Quick Reference

- **Upper bound / worst case** → **Big-O**.
- **Lower bound / best case** → **Big-Omega**.
- **Exact growth (tight)** → **Big-Theta**.
- **Simplify** by dropping constants and lower-order terms; keep the **dominant** term.

---

## For the interview

- Say **Big-O** for worst case unless asked for best (Omega) or tight bound (Theta). Avoid over-specifying (e.g. O(2n²)); use O(n²).
- If asked "difference between Big-O and Big-Omega": O = upper bound (at most), Ω = lower bound (at least), Θ = both (tight).
