# Time and Space Complexity — Overview

This folder contains **highly detailed notes** on **Time Complexity** and **Space Complexity** for algorithms and data structures. Use this file as the central index and high-level reference for interview preparation, notes, and future study.

---

## Why Complexity Analysis Matters

- **Scalability**: Tells you how your algorithm behaves as input size \( n \) grows (e.g. \( n = 10 \) vs \( n = 10^6 \)).
- **Comparison**: Lets you compare algorithms without running them on every machine and dataset.
- **Interview staple**: Almost every technical interview asks for time and space complexity of your solution.
- **Design decisions**: Helps choose the right data structure (e.g. HashMap vs TreeMap) and algorithm (e.g. binary search vs linear search).

---

## What We Analyze

| Concept | Meaning |
|--------|--------|
| **Time complexity** | How the **number of basic operations** (comparisons, assignments, arithmetic) grows as a function of input size \( n \). Expressed using asymptotic notation (e.g. \( O(n^2) \)). |
| **Space complexity** | How much **extra memory** (beyond the input) the algorithm uses as a function of \( n \). Includes auxiliary arrays, recursion call stack, etc. |

We care about **growth rate** as \( n \to \infty \), not exact operation counts or constant factors (hence asymptotic notation).

---

## Asymptotic Notation at a Glance

| Notation | Name | Meaning (informal) |
|----------|------|--------------------|
| **Big-O** \( O(g(n)) \) | Upper bound | "Worst case" growth; algorithm does **no worse** than \( c \cdot g(n) \) for large \( n \). |
| **Big-Omega** \( \Omega(g(n)) \) | Lower bound | "Best case" growth; algorithm does **at least** \( c \cdot g(n) \) for large \( n \). |
| **Big-Theta** \( \Theta(g(n)) \) | Tight bound | Growth is **exactly** like \( g(n) \) (both upper and lower bound). |
| **Little-o** \( o(g(n)) \) | Strict upper bound | Growth is **strictly slower** than \( g(n) \). |
| **Little-omega** \( \omega(g(n)) \) | Strict lower bound | Growth is **strictly faster** than \( g(n) \). |

In interviews, **Big-O** is used most often to describe worst-case time or space.

---

## Common Complexity Classes (Quick Reference)

| Class | Name | Example |
|-------|------|--------|
| \( O(1) \) | Constant | Array index access, hash table lookup |
| \( O(\log n) \) | Logarithmic | Binary search, balanced BST operations |
| \( O(n) \) | Linear | Single loop over \( n \) elements, linear search |
| \( O(n \log n) \) | Linearithmic | Merge sort, heap sort, efficient comparison sorts |
| \( O(n^2) \) | Quadratic | Nested loops (e.g. bubble sort, selection sort) |
| \( O(n^3) \) | Cubic | Three nested loops (e.g. naive matrix multiplication) |
| \( O(2^n) \) | Exponential | Recursive Fibonacci (naive), subset generation |
| \( O(n!) \) | Factorial | Permutations, brute-force TSP |

---

## Document Index

| # | File | Topic |
|---|------|--------|
| 0 | **00_Complexity_Analysis_Overview.md** | This file — overview and index |
| 1 | [01_Asymptotic_Notation_Big_O_Theta_Omega.md](01_Asymptotic_Notation_Big_O_Theta_Omega.md) | Formal definitions of Big-O, Θ, Ω, and rules |
| 2 | [02_Time_Complexity_Deep_Dive.md](02_Time_Complexity_Deep_Dive.md) | Best / average / worst case, counting operations, loops |
| 3 | [03_Space_Complexity_Deep_Dive.md](03_Space_Complexity_Deep_Dive.md) | Auxiliary space, recursion stack, in-place algorithms |
| 4 | [04_Common_Complexity_Classes_With_Examples.md](04_Common_Complexity_Classes_With_Examples.md) | O(1), O(log n), O(n), O(n²), etc. with code examples |
| 5 | [05_Recurrence_Relations_And_Master_Theorem.md](05_Recurrence_Relations_And_Master_Theorem.md) | Recurrences and Master Theorem for divide-and-conquer |
| 6 | [06_Data_Structures_Operations_Complexity.md](06_Data_Structures_Operations_Complexity.md) | Complexity of common DS operations (arrays, lists, trees, maps) |
| 7 | [07_Interview_Cheatsheet_And_FAQ.md](07_Interview_Cheatsheet_And_FAQ.md) | Quick reference and frequently asked interview questions |

---

## How to Use This Folder

- **Learning**: Start with **00** (this file), then **01** (notation), then **02** and **03** (time and space). Use **04** and **05** for examples and recurrences.
- **Reference**: Use **06** when you need complexity of a specific data structure operation; use **04** for "what is O(n log n)?" style lookups.
- **Interview prep**: Review **07** (cheatsheet and FAQ) and **04** (common classes with examples) before interviews.

---

## Key Takeaways

1. **Big-O** = upper bound (worst case); **Omega** = lower bound (best case); **Theta** = tight bound.
2. **Time** = growth of number of operations; **Space** = growth of extra memory (including recursion stack).
3. **Constants and lower-order terms** are dropped in Big-O (e.g. \( 5n^2 + 3n + 10 \to O(n^2) \)).
4. **Recursion** contributes both time (number of calls × work per call) and space (stack depth).
5. **In-place** usually means \( O(1) \) extra space (excluding space for the input).

---

## For the interview

- Always state **time** and **space** complexity; use **Big-O** for worst case unless asked for best/average.
- Define **n** clearly (array length, nodes, edges, etc.) so the interviewer knows what you're measuring.
- Have **07_Interview_Cheatsheet_And_FAQ.md** and **04** (common classes) handy for last-minute revision.
